# Controle de Manutenções de Veículo

- **Nome:** ruanito amaral mota
- **Turma:** g
- **Tema:** manutenções de um veículo

## Requisitos funcionais
- RF01: o app deve cadastrar uma manutenção com serviço, categoria, valor, quilometragem e data.
- RF02: o app deve recusar campos vazios, números inválidos e datas inexistentes.
- RF03: o app deve listar as manutenções e mantê-las após girar a tela ou ser fechado.
- RF04: o app deve buscar uma manutenção por ID.
- RF05: o app deve editar uma manutenção existente.
- RF06: o app deve excluir uma manutenção somente após confirmação.
- RF07: o app deve avisar o usuário e registrar no Logcat as falhas do banco.

## Matriz de rastreabilidade
| Requisito | Classes | Teste |
|---|---|---|
| RF01 | CadastroManutencaoActivity, ManutencaoDao | ManutencaoValidatorTest#deveAceitarManutencaoValida |
| RF02 | ManutencaoValidator, ValidacaoException | deveRecusarServicoVazio, deveRecusarValorZero, deveRecusarKmNegativa, deveRecusarDataInexistente |
| RF03 | MainActivity, ManutencaoAdapter, DatabaseHelper | Manual: cadastrar, girar, fechar e reabrir |
| RF04 | MainActivity, ManutencaoDao | Manual: buscar ID existente e inexistente |
| RF05 | CadastroManutencaoActivity, ManutencaoDao | Manual: editar e conferir a lista |
| RF06 | MainActivity, ManutencaoDao | Manual: cancelar e depois confirmar |
| RF07 | ManutencaoDao | Revisão de código (try/catch e Log.e) |

## Como rodar
1. Abra a pasta no Android Studio e aguarde o Gradle sincronizar.
2. Execute o módulo `app` em um emulador ou aparelho com Android 7.0 (API 24) ou superior.
3. Testes: `./gradlew test`.

## Capturas de tela
Adicione `docs/lista.png`, `docs/cadastro.png` e `docs/exclusao.png`.

![Lista](docs/lista.png)
![Cadastro](docs/cadastro.png)
![Exclusão](docs/exclusao.png)

## Defeito corrigido com o depurador
- **Sintoma:** a data 31/02/2026 era aceita.
- **Onde:** `ManutencaoValidator.validar`, que conferia só o formato com expressão regular.
- **Correção:** `SimpleDateFormat` com `setLenient(false)`, no método `dataValida`.
