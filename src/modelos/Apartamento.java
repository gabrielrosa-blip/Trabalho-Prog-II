package modelos;

import enums.CategoriaImovel;
import enums.StatusImovel;

import java.time.LocalDate;

public class Apartamento extends ImovelResidencial {
    private final int andar;
    private final Double valorCondominio;
    private final Boolean possuiPortaria24h;

    public Apartamento(CategoriaImovel categoriaImovel,
                       StatusImovel statusImovel, LocalDate dataConstrucao,
                       LocalDate dataDisponizacao, Endereco endereco,
                       double valorSugerido, ClienteProprietario proprietarioInicial,
                       int qtdQuartos, int qtdSuites, int qtdSalasEstar,
                       int qtdSalasJantar, int vagasGaragem, double areaM2,
                       boolean possuiArmario, String descricao, int andar,
                       Double valorCondominio, Boolean possuiPortaria24h) {
        super(categoriaImovel, statusImovel, dataConstrucao, dataDisponizacao, endereco, valorSugerido,
                proprietarioInicial, qtdQuartos, qtdSuites, qtdSalasEstar, qtdSalasJantar,
                vagasGaragem, areaM2, possuiArmario, descricao);
        this.andar = andar;
        if (valorCondominio == null) {
            this.valorCondominio = 0.0;
        } else {
            this.valorCondominio = valorCondominio;
        }
        this.possuiPortaria24h = possuiPortaria24h;
    }

    @Override
    public String exibirDetalhes() {
        String portaria = "Não";
        if (possuiPortaria24h != null && possuiPortaria24h) {
            portaria = "Sim";
        }

        return "Apartamento #" + getCodigo()
                + " | " + andar + "º Andar"
                + " | Área: " + areaM2 + "m²"
                + " | " + qtdQuartos + " Quartos"
                + " | Condomínio: R$ " + valorCondominio
                + " | Portaria 24h: " + portaria
                + " | Valor R$ " + getValorSugirido()
                + " | Status: " + getStatusImovel();
    }
}