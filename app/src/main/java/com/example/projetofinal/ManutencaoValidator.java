package com.example.projetofinal;



import com.example.projetofinal.ManutencaoValidatorTest;

/**
 * Valida regras de negócio e campos obrigatórios de {@link Manutencao} fora da UI.
 */
public class ManutencaoValidator {

    /**
     * Valida e normaliza os dados de uma manutenção antes de salvar ou atualizar.
     *
     * @param manutencao registro a ser validado
     * @throws ManutencaoValidatorTest quando algum dado for inválido ou obrigatório estiver vazio
     */
    public void validar(Manutencao manutencao) throws ManutencaoValidatorTest {
        if (manutencao == null) {
            throw new ManutencaoValidatorTest("A manutenção não pode ser nula.");
        }

        String servico = limparTexto(manutencao.getServico());
        if (servico.isEmpty()) {
            throw new ManutencaoValidatorTest("O campo serviço é obrigatório.");
        }

        String categoria = limparTexto(manutencao.getCategoria());
        if (categoria.isEmpty()) {
            throw new ManutencaoValidatorTest("O campo categoria é obrigatório.");
        }

        if (manutencao.getValor() <= 0) {
            throw new ManutencaoValidatorTest("O valor deve ser maior que zero.");
        }

        if (manutencao.getQuilometragem() < 0) {
            throw new ManutencaoValidatorTest("A quilometragem não pode ser negativa.");
        }

        String data = limparTexto(manutencao.getData());
        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new ManutencaoValidatorTest("A data deve estar no formato dd/MM/aaaa.");
        }

        manutencao.setServico(servico);
        manutencao.setCategoria(categoria);
        manutencao.setData(data);
    }

    private String limparTexto(String texto) {
        return texto == null ? "" : texto.trim();
    }
}