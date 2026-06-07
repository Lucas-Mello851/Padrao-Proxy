package padroesestruturais.proxy;

import java.util.List;

public interface IProntuario {
    List<String> obterDadosPessoais();
    List<String> obterHistoricoClinico(Profissional profissional);
}
