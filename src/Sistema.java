import enums.CategoriaImovel;
import enums.FormaPagamento;
import enums.StatusImovel;
import enums.TipoTransacao;
import modelos.*;
import servico.ServicoImobiliaria;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import excecoes.CpfDuplicadoException;

public class Sistema {
    public static ServicoImobiliaria servico = new ServicoImobiliaria();
    public static Scanner scanner = new Scanner(System.in);
    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        carregarDadosIniciais();

        int opcao = -1;
        while (opcao != 0) {
            IO.println("\n=== SISTEMA DE GESTÃO IMOBILIÁRIA ===");
            IO.println("1. Cadastrar Cliente Proprietário");
            IO.println("2. Cadastrar Cliente Usuário (Comprador/Locatário)");
            IO.println("3. Cadastrar Imóvel (Casa, Apartamento, Sala Comercial, Terreno)");
            IO.println("4. Listar todos os imóveis");
            IO.println("5. Filtrar imóveis por Status (Venda/Locação/Vendidos/Locados)");
            IO.println("6. Filtrar imóveis por Bairro");
            IO.println("7. Realizar Transação (Venda ou Locação)");
            IO.println("8. Listar Contratos / Transações");
            IO.println("9. Consultar Salário e Comissões dos Funcionários");
            IO.println("0. Sair");

            opcao = lerInt("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        menuCadastrarProprietario();
                        break;
                    case 2:
                        menuCadastrarUsuario();
                        break;
                    case 3:
                        menuCadastrarImovel();
                        break;
                    case 4:
                        List<Imovel> todos = servico.listarTodosImoveis();
                        if (todos.isEmpty()) {
                            IO.println("Nenhum imóvel cadastrado.");
                        } else {
                            todos.forEach(i -> IO.println(i.exibirDetalhes()));
                        }
                        break;
                    case 5:
                        menuFiltroStatus();
                        break;
                    case 6:
                        menuFiltroBairro();
                        break;
                    case 7:
                        menuNovaTransacao();
                        break;
                    case 8:
                        List<Transacao> transacoes = servico.listarTransacoes();
                        if (transacoes.isEmpty()) {
                            IO.println("Nenhuma transação registrada.");
                        } else {
                            transacoes.forEach(t -> IO.println(t));
                        }
                        break;
                    case 9:
                        exibirFolhaPagamento();
                        break;
                    case 0:
                        IO.println("Encerrando sistema...");
                        break;
                    default:
                        IO.println("Opção inválida.");
                        break;
                }
            } catch (Exception e) {
                IO.println("Erro na operação: " + e.getMessage());
            }
        }
    }

    //MÉTODOS AUXILIARES DE LEITURA SEGURA
    private static int lerInt(String mensagem) {
        while (true) {
            IO.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                IO.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            IO.print(mensagem);
            try {
                String valorStr = scanner.nextLine().trim().replace(",", ".");
                double valor = Double.parseDouble(valorStr);
                if (valor >= 0) {
                    return valor;
                }
                IO.println("O valor não pode ser negativo.");
            } catch (NumberFormatException e) {
                IO.println("Valor invalido, insira um valor positivo");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            IO.print(mensagem);
            try {
                return LocalDate.parse(scanner.nextLine().trim(), formatter);
            } catch (DateTimeParseException e) {
                IO.println("Data inválida. Use o formato dd/MM/yyyy (ex: 15/08/2020).");
            }
        }
    }

    private static Endereco lerEndereco() {
        Endereco end1 = new Endereco("Rua das Acácias", "120", "", "Centro", "Uberlândia", "MG", "38400-100");
        Endereco end2 = new Endereco("Av. Rondon Pacheco", "4500", "Bloco B, Ap 802", "Saraiva", "Uberlândia", "MG", "38408-404");
        Endereco end3 = new Endereco("Av. João Naves", "2100", "Sala 305", "Santa Mônica", "Uberlândia", "MG", "38408-100");
        Endereco end4 = new Endereco("Rua dos Ipês", "55", "", "Jardim Karaíba", "Uberlândia", "MG", "38411-120");
        while (true) {
            IO.println("Escolha uma opção:");
            IO.println("1 - RUA DAS ACÁCIAS| 2 - Av. RONDON PACHECO| 3- Av. JOÃO NAVES| 4 - RUA DOS IPÊS| 5 - REGISTRAR NOVO ENDEREÇO");
            int opc = lerInt("Opção: ");
            switch (opc) {
                case 1:
                    return end1;
                case 2:
                    return end2;
                case 3:
                    return end3;
                case 4:
                    return end4;
                case 5:
                    IO.print("Logradouro (Rua/Av): ");
                    String logradouro = scanner.nextLine();
                    IO.print("Número: ");
                    String numero = scanner.nextLine();
                    IO.print("Complemento (opcional): ");
                    String complemento = scanner.nextLine();
                    IO.print("Bairro: ");
                    String bairro = scanner.nextLine();
                    IO.print("Cidade: ");
                    String cidade = scanner.nextLine();
                    IO.print("Estado (UF): ");
                    String estado = scanner.nextLine();
                    IO.print("CEP: ");
                    String cep = scanner.nextLine();
                    return new Endereco(logradouro, numero, complemento, bairro, cidade, estado, cep);
                default:
                    IO.println("Erro: opção inválida!");
            }
        }
    }

    private static List<String> lerTelefones() {
        List<String> telefones = new ArrayList<>();
        while (true) {
            IO.print("Telefone principal: ");
            String principal = scanner.nextLine().trim();
            if (!principal.isEmpty()) {
                telefones.add(principal);
                break;
            }
            IO.println("O telefone principal não pode ficar em branco");
        }
        if (lerBoolean("Deseja adicionar outro telefone?")) {
            IO.print("Telefone secundário: ");
            String secundario = scanner.nextLine().trim();
            if (!secundario.isEmpty()) {
                telefones.add(secundario);
            }
        }
        return telefones;
    }

    private static boolean lerBoolean(String mensagem) {
        IO.print(mensagem + " (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }

    private static String lerCpf(String mensagem) {
        while (true) {
            IO.println(mensagem);
            String limpo = scanner.nextLine().trim();

            if (!limpo.matches("\\d{11}")) {
                IO.println("CPF inválido: digite apenas os 11 números, sem pontos ou traços.");
                continue;
            }

            if (limpo.matches("(\\d)\\1{10}")) {
                IO.println("CPF inválido: sequência de dígitos repetidos.");
                continue;
            }

            return limpo;
        }
    }

    private static String formatarCpf(String cpf) {
        if (cpf == null) {
            return "";
        }
        String limpo = cpf.trim();
        if (!limpo.matches("\\d{11}")) {
            return cpf;
        }
        return limpo.replaceFirst("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }

    //CADASTRO DE CLIENTE PROPRIETÁRIO
    private static void menuCadastrarProprietario() {
        IO.println("\n--- Cadastro de Cliente Proprietário ---");

        String cpf = lerCpf("CPF: ");

        if (servico.buscarProprietarioPorCpf(cpf).isPresent()) {
            throw new CpfDuplicadoException("Já existe um proprietário cadastrado com este CPF.");
        }

        IO.print("Nome completo: ");
        String nome = scanner.nextLine();
        Endereco endereco = lerEndereco();
        List<String> telefones = lerTelefones();
        IO.print("E-mail: ");
        String email = scanner.nextLine();
        IO.print("Sexo: ");
        String sexo = scanner.nextLine();
        IO.print("Estado Civil: ");
        String estadoCivil = scanner.nextLine();
        IO.print("Profissão: ");
        String profissao = scanner.nextLine();

        ClienteProprietario prop = new ClienteProprietario(nome, cpf, endereco, telefones, email, sexo, estadoCivil, profissao);
        servico.cadastrarProprietario(prop);
        IO.println("Proprietário " + nome + " cadastrado com sucesso!");
    }

    //CADASTRO DE CLIENTE USUÁRIO
    private static void menuCadastrarUsuario() {
        IO.println("\n--- Cadastro de Cliente Usuário (Comprador/Locatário) ---");

        String cpf = lerCpf("CPF: ");

        if (servico.buscarUsuarioPorCpf(cpf).isPresent()) {
            throw new CpfDuplicadoException("Já existe um cliente usuário cadastrado com este CPF.");
        }

        IO.print("Nome completo: ");
        String nome = scanner.nextLine();
        Endereco endereco = lerEndereco();
        List<String> telefones = lerTelefones();
        IO.print("E-mail: ");
        String email = scanner.nextLine();
        IO.print("Sexo: ");
        String sexo = scanner.nextLine();
        IO.print("Estado Civil: ");
        String estadoCivil = scanner.nextLine();
        IO.print("Profissão: ");
        String profissao = scanner.nextLine();

        ClienteUsuario usuario = new ClienteUsuario(nome, cpf, endereco, telefones, email, sexo, estadoCivil, profissao);

        if (lerBoolean("O cliente pretende ALUGAR um imóvel (exige 1 fiador e 2 indicações)?")) {
            IO.println(">> Dados do Fiador:");
            IO.print("Nome do Fiador: ");
            String nomeFiador = scanner.nextLine();

            String cpfFiador = lerCpf("CPF do Fiador: ");

            IO.print("Telefone do Fiador: ");
            String telFiador = scanner.nextLine();
            double rendaFiador = lerDouble("Renda Mensal do Fiador (R$): ");
            usuario.adicionarFiador(new Fiador(nomeFiador, cpfFiador, telFiador, rendaFiador));

            for (int i = 1; i <= 2; i++) {
                IO.println(">> Indicação #" + i + ":");
                IO.print("Nome: ");
                String nomeInd = scanner.nextLine();
                IO.print("Telefone: ");
                String telInd = scanner.nextLine();
                IO.print("Relação (ex: Amigo, Chefe): ");
                String relInd = scanner.nextLine();
                usuario.adicionarIndicacao(new Indicacao(nomeInd, telInd, relInd));
            }
        }

        servico.cadastrarUsuario(usuario);
        IO.println("Cliente Usuário " + nome + " cadastrado com sucesso!");
    }

    //CADASTRO DE IMÓVEL
    private static void menuCadastrarImovel() {
        if (servico.listarProprietarios().isEmpty()) {
            IO.println("Cadastre ao menos um Cliente Proprietário antes de cadastrar um imóvel.");
            return;
        }

        IO.println("\n--- Cadastro de Imóvel ---");
        IO.println("Proprietários disponíveis:");
        servico.listarProprietarios().forEach(p -> IO.println("- " + p.getNome() + " (CPF: " + formatarCpf(p.getCpf()) + ")"));

        String cpfProp = lerCpf("Informe o CPF do Proprietário principal: ");
        ClienteProprietario propPrincipal = servico.buscarProprietarioPorCpf(cpfProp)
                .orElseThrow(() -> new IllegalArgumentException("Proprietário não encontrado com o CPF informado."));

        int catOp = lerInt("Categoria do Imóvel: 1-CASA | 2-APARTAMENTO | 3-SALA COMERCIAL | 4-TERRENO: ");
        if (catOp < 1 || catOp > 4) {
            throw new IllegalArgumentException("Categoria de imóvel inválida.");
        }

        StatusImovel status;
        while(true) {
            int statusOp = lerInt("Finalidade: 1-DISPONÍVEL PARA VENDA | 2-DISPONÍVEL PARA LOCAÇÃO: ");
            if (statusOp == 1) {
                status = StatusImovel.DISPONIVEL_VENDA;
                break;
            } else if (statusOp == 2) {
                status = StatusImovel.DISPONIVEL_LOCACAO;
                break;
            } else {
                System.out.println("Finalidade inválida. Escolha 1 ou 2.");
            }
        }
        LocalDate dataConstrucao = lerData("Data de construção (dd/MM/yyyy): ");
        LocalDate dataDisponibilizacao = LocalDate.now();

        IO.println(">> Endereço do Imóvel:");
        Endereco enderecoImovel = lerEndereco();

        String finalidade;

        if(status == StatusImovel.DISPONIVEL_VENDA)
            finalidade = "venda";
        else
            finalidade = "aluguel";

        double valorSugerido = lerDouble("Valor sugerido ("+finalidade+") (R$): ");

        Imovel novoImovel = null;

        switch (catOp) {
            case 1: {
                int quartos = lerInt("Quantidade de quartos: ");
                int suites = lerInt("Quantidade de suítes: ");
                int salasEstar = lerInt("Quantidade de salas de estar: ");
                int salasJantar = lerInt("Quantidade de salas de jantar: ");
                int vagas = lerInt("Número de vagas na garagem: ");
                double area = lerDouble("Área (m²): ");
                boolean armario = lerBoolean("Possui armário embutido?");
                IO.print("Descrição adicional: ");
                String desc = scanner.nextLine();

                novoImovel = new Casa(status, dataConstrucao, dataDisponibilizacao, enderecoImovel, valorSugerido,
                        propPrincipal, quartos, suites, salasEstar, salasJantar, vagas, area, armario, desc);
                break;
            }
            case 2: {
                int quartos = lerInt("Quantidade de quartos: ");
                int suites = lerInt("Quantidade de suítes: ");
                int salasEstar = lerInt("Quantidade de salas de estar: ");
                int salasJantar = lerInt("Quantidade de salas de jantar: ");
                int vagas = lerInt("Número de vagas na garagem: ");
                double area = lerDouble("Área (m²): ");
                boolean armario = lerBoolean("Possui armário embutido?");
                IO.print("Descrição adicional: ");
                String desc = scanner.nextLine();
                int andar = lerInt("Andar: ");
                double condominio = lerDouble("Valor do condomínio (R$): ");
                boolean portaria = lerBoolean("Possui portaria 24h?");
                CategoriaImovel apartamento = CategoriaImovel.APARTAMENTO;

                novoImovel = new Apartamento(apartamento, status, dataConstrucao, dataDisponibilizacao, enderecoImovel, valorSugerido,
                        propPrincipal, quartos, suites, salasEstar, salasJantar, vagas, area, armario, desc,
                        andar, condominio, portaria);
                break;
            }
            case 3: {
                double area = lerDouble("Área (m²): ");
                int banheiros = lerInt("Quantidade de banheiros: ");
                int comodos = lerInt("Quantidade de cômodos: ");
                CategoriaImovel salaComercial = CategoriaImovel.SALA_COMERICAL;

                novoImovel = new SalaComercial(salaComercial, status, dataConstrucao, dataDisponibilizacao, enderecoImovel, valorSugerido,
                        propPrincipal, area, banheiros, comodos);
                break;
            }
            case 4: {
                double area = lerDouble("Área total (m²): ");
                double largura = lerDouble("Largura (m): ");
                double comprimento = lerDouble("Comprimento (m): ");
                boolean acliveDeclive = lerBoolean("Possui aclive/declive?");
                CategoriaImovel terreno = CategoriaImovel.TERRENO;

                novoImovel = new Terreno(terreno, status, dataConstrucao, dataDisponibilizacao, enderecoImovel, valorSugerido,
                        propPrincipal, area, largura, comprimento, acliveDeclive);
                break;
            }
        }

        servico.cadastrarImovel(novoImovel);
        while (lerBoolean("Deseja vincular outro proprietário a este imóvel?")) {

            IO.println("Proprietários disponíveis:");
            servico.listarProprietarios().forEach(p -> IO.println("- " + p.getNome() + " (CPF: " + formatarCpf(p.getCpf()) + ")"));


            String cpfCoProp = lerCpf("CPF do co-proprietário: ");

            if(cpfCoProp.equals(cpfProp)){
                IO.println("Não é possivel colocar proprietário como co-proprietário");
                continue;
            }

            ClienteProprietario coProp = servico.buscarProprietarioPorCpf(cpfCoProp)
                    .orElseThrow(() -> new IllegalArgumentException("Co-proprietário não encontrado."));

            if (novoImovel.getProprietarios().contains(coProp)) {
                IO.println("Este co-proprietário já está vinculado a este imóvel.");
                continue;
            }

            novoImovel.adicionarProprietario(coProp);
            IO.println("Co-proprietário " + coProp.getNome() + " vinculado com sucesso!");
        }

        IO.println("Imóvel cadastrado com sucesso! Código gerado: #" + novoImovel.getCodigo());
    }

    //TRANSAÇÃO USANDO CLIENTES CADASTRADOS
    private static void menuNovaTransacao() {
        if (servico.listarFuncionarios().isEmpty()) {
            throw new IllegalStateException("Nenhum funcionário cadastrado para intermediar a transação.");
        }

        List<Imovel> disponiveis = servico.listarTodosImoveis().stream()
                .filter(i -> i.getStatusImovel() ==
                        StatusImovel.DISPONIVEL_VENDA || i.getStatusImovel() ==
                        StatusImovel.DISPONIVEL_LOCACAO).collect(Collectors.toList());

        if (disponiveis.isEmpty()) {
            IO.println("Nenhum imóvel disponível para venda ou locação no momento.");
            return;
        }

        IO.println("\n--- Nova Transação (Venda / Locação) ---");
        IO.println("Imóveis disponíveis:");
        disponiveis.forEach(i -> IO.println(i.exibirDetalhes()));

        int cod = lerInt("Informe o código do imóvel: ");
        Imovel imovel = disponiveis.stream()
                .filter(i -> i.getCodigo() == cod)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado ou indisponível."));

        if (servico.listarUsuarios().isEmpty()) {
            throw new IllegalStateException("Nenhum Cliente Usuário cadastrado. Cadastre-o na opção 2.");
        }

        IO.println("Clientes Usuários cadastrados:");
        servico.listarUsuarios().forEach(u -> IO.println("- " + u.getNome() + " (CPF: " + formatarCpf(u.getCpf()) + ")"));

        String cpfCliente = lerCpf("Informe o CPF do Cliente Usuário: ");
        ClienteUsuario cliente = servico.buscarUsuarioPorCpf(cpfCliente)
                .orElseThrow(() -> new IllegalArgumentException("Cliente Usuário não encontrado. Cadastre-o na opção 2."));

        TipoTransacao tipo = TipoTransacao.LOCACAO;
        double percentual = 0.10;
        if (imovel.getStatusImovel() == StatusImovel.DISPONIVEL_VENDA) {
            tipo = TipoTransacao.VENDA;
            percentual = 0.06;
        }

        // SELEÇÃO DOS FUNCIONÁRIOS
        List<Funcionario> funcionarios = servico.listarFuncionarios();
        Funcionario func;
        if (funcionarios.size() == 1) {
            func = funcionarios.getFirst();
        } else {
            IO.println("Corretores disponíveis:");
            for (int i = 0; i < funcionarios.size(); i++) {
                IO.println((i + 1) + " - " + funcionarios.get(i).getNome());
            }
            int funcOp = lerInt("Escolha o corretor responsável: ");
            if (funcOp < 1 || funcOp > funcionarios.size()) {
                throw new IllegalArgumentException("Corretor inválido.");
            }
            func = funcionarios.get(funcOp - 1);
        }

        double valorReal = lerDouble("Valor real fechado (R$): ");
        double valorImobiliaria = valorReal * percentual;
        double comissao = valorImobiliaria * 0.50;

        int opcaoPagamento = lerInt("Forma de Pagamento: 1-PIX | 2-TRANSFERÊNCIA | 3-CARTÃO | 4-BOLETO | 5-FINANCIAMENTO: ");
        FormaPagamento[] formas = FormaPagamento.values();
        if (opcaoPagamento < 1 || opcaoPagamento > formas.length) {
            throw new IllegalArgumentException("Forma de pagamento inválida.");
        }
        FormaPagamento formaPagamento = formas[opcaoPagamento - 1];

        Transacao nova = new Transacao(tipo, LocalDate.now(), imovel, cliente, func, valorReal, valorImobiliaria, comissao, formaPagamento);
        servico.registrarTransacao(nova);
        IO.println("Transação registrada com sucesso!\n" + nova);
    }

    private static void menuFiltroStatus() {
        int opcao = lerInt("Status disponíveis: 1-DISPONIVEL_VENDA | 2-DISPONIVEL_LOCACAO | 3-VENDIDO | 4-LOCADO: ");
        StatusImovel[] statuses = StatusImovel.values();
        if (opcao < 1 || opcao > statuses.length) {
            throw new IllegalArgumentException("Opção de status inválida.");
        }
        StatusImovel status = statuses[opcao - 1];
        List<Imovel> filtrados = servico.filtrarPorStatus(status);
        if (filtrados.isEmpty()) {
            IO.println("Nenhum imóvel encontrado.");
        } else {
            filtrados.forEach(i -> IO.println(i.exibirDetalhes()));
        }
    }

    private static void menuFiltroBairro() {
        IO.print("Digite o nome do bairro: ");
        List<Imovel> filtrados = servico.filtrarPorBairro(scanner.nextLine());
        if (filtrados.isEmpty()) {
            IO.println("Nenhum imóvel encontrado neste bairro.");
        } else {
            filtrados.forEach(i -> IO.println(i.exibirDetalhes()));
        }
    }

    private static void exibirFolhaPagamento() {
        List<Funcionario> funcionarios = servico.listarFuncionarios();
        if (funcionarios.isEmpty()) {
            IO.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (Funcionario f : funcionarios) {
            IO.println("Funcionário: " + f.getNome() + " (" + f.getCargo() + ")"
                    + " | Login: " + f.getUser()
                    + " | Hash Senha (" + f.getPassword().length() + " chars)"
                    + " | Salário Total: R$ " + f.calcularSalarioTotal());
        }
    }

    private static void carregarDadosIniciais() {

        Endereco end1 = new Endereco("Rua das Acácias", "120", "", "Centro", "Uberlândia", "MG", "38400-100");

        Funcionario ramonSosa = new Funcionario(
                "Ramón Sosa", "12345678901", end1, Arrays.asList("94991197003"),
                "sosaGolDoTitulo@gmail.com", "(88) 55557777", LocalDate.of(2026, 12, 7),
                "Gerente", 8000.0, "Sosa_Heroi4", "gol_52'2T"
        );
        servico.cadastrarFuncionario(ramonSosa);

        ClienteProprietario propTeste = new ClienteProprietario(
                "Proprietário Teste", "98765432100", end1, Arrays.asList("94999999999"),
                "prop@teste.com", "M", "Solteiro", "Autônomo"
        );
        servico.cadastrarProprietario(propTeste);

        servico.cadastrarImovel(new Casa(
                StatusImovel.DISPONIVEL_VENDA, LocalDate.of(2020, 5, 10), LocalDate.now(),
                end1, 350000.0, propTeste, 3, 1, 1, 1, 2, 180.0, true, "Casa de teste"
        ));
    }
}