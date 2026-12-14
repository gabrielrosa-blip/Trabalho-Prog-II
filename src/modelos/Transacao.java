package modelos;

import enums.FormaPagamento;
import enums.StatusImovel;
import enums.TipoTransacao;
import excecoes.ImovelIndisponivelException;
import excecoes.TransacaoInvalidaException;

import java.time.LocalDate;

public class Transacao {

    private static int sequenciaContrato = 1000;
    private int numeroContrato;
    private TipoTransacao tipoTransacao;
    private LocalDate dataTransacao;
    private Imovel imovel;
    private ClienteUsuario clienteUsuario;
    private Funcionario funcionario;
    private double valorReal;
    private double valorImobiliaria;
    private double comissaoFuncionario;
    private FormaPagamento formaPagamento;

    public Transacao(TipoTransacao tipoTransacao, LocalDate dataTransacao,  Imovel imovel,
                     ClienteUsuario clienteUsuario, Funcionario funcionario, double valorReal, double valorImobiliaria,
                     double comissaoFuncionario, FormaPagamento formaPagamento) {
        validarTransacao(tipoTransacao, imovel, clienteUsuario, funcionario);

        this.numeroContrato = sequenciaContrato++;
        this.tipoTransacao = tipoTransacao;
        this.dataTransacao = dataTransacao;
        this.imovel = imovel;
        this.clienteUsuario = clienteUsuario;
        this.funcionario = funcionario;
        this.valorReal = valorReal;
        this.valorImobiliaria = valorImobiliaria;
        this.comissaoFuncionario = comissaoFuncionario;
        this.formaPagamento = formaPagamento;

        efetivar();
    }

    private void validarTransacao(TipoTransacao tipoTransacao, Imovel imovel, ClienteUsuario clienteUsuario,
                                  Funcionario funcionario){
        if(tipoTransacao == null || imovel == null || clienteUsuario == null || funcionario == null){
            throw new IllegalArgumentException("Tipo, imóvel, cliente e funcionário são obrigatórios.");
        }
        if(tipoTransacao == TipoTransacao.VENDA && imovel.getStatusImovel() != StatusImovel.DISPONIVEL_VENDA){
            throw new ImovelIndisponivelException("Imóvel não está disponível para venda.");
        }
        if(tipoTransacao == TipoTransacao.LOCACAO){
            if(imovel.getStatusImovel() != StatusImovel.DISPONIVEL_LOCACAO){
                throw new ImovelIndisponivelException("Imóvel não está disponível para locação.");
            }
            if(!clienteUsuario.validarRequisitosLocacao()){
                throw new TransacaoInvalidaException("Locação negada: o cliente usuário precisa de pelo menos 1 fiador e 2 indicações.");
            }
        }
    }

    public void efetivar(){
        if (tipoTransacao == TipoTransacao.VENDA) {
            imovel.setStatusImovel(StatusImovel.VENDIDO);
        } else {
            imovel.setStatusImovel(StatusImovel.LOCADO);
        }
        imovel.setDataFechamento(dataTransacao);
        funcionario.registrarTransacao(this);
    }

    public int getNumeroContrato(){
        return numeroContrato;
    }

    public double getComissaoFuncionario() {
        return comissaoFuncionario;
    }

    @Override
    public String toString(){
        return "Contrato #" + numeroContrato + " [" + tipoTransacao + "]"
                + " | Data: " + dataTransacao
                + " | Imóvel #" + imovel.getCodigo() + " (" + imovel.getCategoriaImovel() + ")"
                + " | Cliente: " + clienteUsuario.getNome()
                + " | Corretor: " + funcionario.getNome()
                + " | Valor Real: R$ " + valorReal
                + " (Imobiliária: R$ " + valorImobiliaria + " / Comissão: R$ " + comissaoFuncionario + ")"
                + " | Pgto: " + formaPagamento;
    }
}