package com.example.projetofinal.validation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.model.ValidacaoException;




/**
 * Valida regras de negócio e campos obrigatórios de {@link Manutencao} fora da UI.
 */
public class ManutencaoValidator {

    /**
     * Valida e normaliza os dados de uma manutenção antes de salvar ou atualizar.
     *
     * @param manutencao registro a ser validado
     * @throws ValidacaoException quando algum dado for inválido ou obrigatório estiver vazio
     */
    public void validar(Manutencao manutencao) throws ValidacaoException {
        if (manutencao == null) {
            throw new ValidacaoException("A manutenção não pode ser nula.");
        }

        String servico = limparTexto(manutencao.getServico());
        if (servico.isEmpty()) {
            throw new ValidacaoException("O campo serviço é obrigatório.");
        }

        String categoria = limparTexto(manutencao.getCategoria());
        if (categoria.isEmpty()) {
            throw new ValidacaoException("O campo categoria é obrigatório.");
        }

        if (!(manutencao.getValor() > 0) || Double.isInfinite(manutencao.getValor())) {
            throw new ValidacaoException("O valor deve ser maior que zero.");
        }

        if (manutencao.getQuilometragem() < 0) {
            throw new ValidacaoException("A quilometragem não pode ser negativa.");
        }

        String data = limparTexto(manutencao.getData());
        if (!dataValida(data)) {
            throw new ValidacaoException("Informe uma data válida (dd/MM/aaaa).");
        }

        manutencao.setServico(servico);
        manutencao.setCategoria(categoria);
        manutencao.setData(data);
    }

    /**
     * Converte os textos do formulário em uma manutenção validada.
     *
     * @throws ValidacaoException se algum campo for inválido
     */
    public Manutencao criar(String servico, String categoria, String valor, String km, String data)
            throws ValidacaoException {
        Manutencao m;
        try {
            m = new Manutencao(0, servico, categoria,
                    Double.parseDouble(limparTexto(valor).replace(',', '.')),
                    Integer.parseInt(limparTexto(km)), data);
        } catch (NumberFormatException e) {
            throw new ValidacaoException("Informe valor e quilometragem numéricos.");
        }
        validar(m);
        return m;
    }

    private boolean dataValida(String data) {
        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) return false;
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.ROOT);
        formato.setLenient(false);
        try {
            formato.parse(data);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private String limparTexto(String texto) {
        return texto == null ? "" : texto.trim();
    }
}