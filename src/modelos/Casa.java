package modelos;

import enums.CategoriaImovel;
import enums.StatusImovel;

import java.time.LocalDate;

public class Casa extends ImovelResidencial {

    public Casa(StatusImovel statusImovel, LocalDate dataConstrucao, LocalDate dataDisponibilizacao,
                Endereco endereco, double valorSugerido, ClienteProprietario proprietarioInicial,
                int qtdQuartos, int qtdSuites, int qtdSalasEstar, int qtdSalasJantar,
                int vagasGaragem, double areaM2, boolean possuiArmarioEmbutido, String descricao){
        super(CategoriaImovel.CASA, statusImovel, dataConstrucao, dataDisponibilizacao, endereco, valorSugerido,
                proprietarioInicial, qtdQuartos, qtdSuites, qtdSalasEstar, qtdSalasJantar,
                vagasGaragem, areaM2, possuiArmarioEmbutido, descricao);
    }

    @Override
    public String exibirDetalhes(){
        return "[CASA #" + getCodigo() + "] " + getEndereco()
                + " | Área: " + areaM2 + "m²"
                + " | " + qtdQuartos + " Quartos (" + qtdSuites + " suítes)"
                + " | " + vagasGaragem + " Vagas"
                + " | Valor Sugerido: R$ " + getValorSugirido()
                + " | Status: " + getStatusImovel()
                + " | Obs: " + descricao;
    }
}