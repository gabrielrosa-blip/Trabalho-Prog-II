package modelos;

import enums.CategoriaImovel;
import enums.StatusImovel;

import java.time.LocalDate;

public class Terreno extends Imovel {
    private final Double areaM2;
    private final Double largura;
    private final Double comprimento;
    private final Boolean possuiAcliveDeclive;

    public Terreno(CategoriaImovel categoriaImovel, StatusImovel statusImovel,
                   LocalDate dataConstrucao, LocalDate dataDisponizacao,
                   Endereco endereco, double valorSugerido,
                   ClienteProprietario proprietarioInicial, Double areaM2,
                   Double largura, Double comprimento,
                   Boolean possuiAcliveDeclive) {
        super(categoriaImovel, statusImovel, dataConstrucao, dataDisponizacao, endereco, valorSugerido, proprietarioInicial);
        this.areaM2 = areaM2;
        this.largura = largura;
        this.comprimento = comprimento;
        this.possuiAcliveDeclive = possuiAcliveDeclive;
    }

    @Override
    public String exibirDetalhes() {
        String aclive = "Não";
        if (possuiAcliveDeclive != null && possuiAcliveDeclive) {
            aclive = "Sim";
        }

        return "Terreno #" + getCodigo() + " " + getEndereco()
                + " | Área: " + areaM2 + "m² (" + largura + "m x " + comprimento + "m)"
                + " | Aclive/Declive: " + aclive
                + " | Valor: R$ " + getValorSugirido()
                + " | Status: " + getStatusImovel();
    }
}