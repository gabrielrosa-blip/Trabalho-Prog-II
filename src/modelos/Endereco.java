package modelos;

public class Endereco {
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco(String logradouro, String numero,
                    String complemento, String bairro,
                    String cidade, String estado, String cep) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public String getBairro() {
        return bairro;
    }

    @Override
    public String toString(){
        String texto = logradouro + ", " + numero;

        if (complemento != null && !complemento.isEmpty()) {
            texto = texto + " (" + complemento + ")";
        }

        return texto + ", " + bairro + ", " + cidade + "/" + estado + " - " + cep;
    }
}