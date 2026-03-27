package com.example.demo;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

@Service
public class PhraseService {

    private static final List<String> PHRASES = List.of(
            "Cada linha de codigo e um gole de progresso. Continue preparando.",
            "Depurar e apenas um quebra-cabeca com recompensa de cafe.",
            "Que seus commits sejam limpos e seu cafe forte.",
            "O melhor codigo e como o melhor cafe: robusto e cheio de energia.",
            "Refatore seu dia, um cafe de cada vez.",
            "Nao apenas escreva codigo, crie algo com carinho de barista.",
            "Suas ideias estao fermentando. Deixe-as compilar em grandeza.",
            "Erros de sintaxe sao oportunidades para mais um cafe.",
            "Codifique com paixao, depure com paciencia e celebre cada build.",
            "A unica coisa melhor que um build bem-sucedido e uma xicara fresca.",
            "Seu codigo, como um bom cafe, melhora com tempo e cuidado.",
            "Nao ha problema que um bom cafe e um bom algoritmo nao ajudem a resolver."
    );

    public String getRandomPhrase() {
        int index = ThreadLocalRandom.current().nextInt(PHRASES.size());
        return PHRASES.get(index);
    }
}
