package padroesestruturais.proxy;

import java.util.Arrays;
import java.util.List;

public class Prontuario implements IProntuario {

    private Integer codigo;
    private String nome;
    private String cidade;
    private String diagnostico;
    private String medicacao;

    public Prontuario(int codigo) {
        this.codigo = codigo;
        Prontuario objeto = BancoProntuarios.getProntuario(codigo);
        this.nome = objeto.nome;
        this.cidade = objeto.cidade;
        this.diagnostico = objeto.diagnostico;
        this.medicacao = objeto.medicacao;
    }

    public Prontuario(Integer codigo, String nome, String cidade, String diagnostico, String medicacao) {
        this.codigo = codigo;
        this.nome = nome;
        this.cidade = cidade;
        this.diagnostico = diagnostico;
        this.medicacao = medicacao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    @Override
    public List<String> obterDadosPessoais() {
        return Arrays.asList(this.nome, this.cidade);
    }

    @Override
    public List<String> obterHistoricoClinico(Profissional profissional) {
        return Arrays.asList(this.diagnostico, this.medicacao);
    }
}
