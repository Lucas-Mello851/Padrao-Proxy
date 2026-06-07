package padroesestruturais.proxy;

import java.util.List;

public class ProntuarioProxy implements IProntuario {

    private Prontuario prontuario;

    private Integer codigo;

    public ProntuarioProxy(Integer codigo) {
        this.codigo = codigo;
    }

    @Override
    public List<String> obterDadosPessoais() {
        if (this.prontuario == null) {
            this.prontuario = new Prontuario(this.codigo);
        }
        return this.prontuario.obterDadosPessoais();
    }

    @Override
    public List<String> obterHistoricoClinico(Profissional profissional) {
        if (!profissional.isMedico()) {
            throw new IllegalArgumentException("Profissional não autorizado");
        }
        if (this.prontuario == null) {
            this.prontuario = new Prontuario(this.codigo);
        }
        return this.prontuario.obterHistoricoClinico(profissional);
    }
}
