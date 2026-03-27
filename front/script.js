document.addEventListener("DOMContentLoaded", () => {
    const generateButton = document.getElementById("generate-button");
    const phraseDisplay = document.getElementById("phrase-display");
    const apiUrl = document.querySelector('meta[name="api-url"]')?.content?.trim();

    if (!generateButton || !phraseDisplay || !apiUrl) {
        return;
    }

    async function fetchMotivationalPhrase() {
        phraseDisplay.textContent = "Buscando sua dose de inspiracao...";
        generateButton.disabled = true;

        try {
            const response = await fetch(apiUrl);

            if (!response.ok) {
                throw new Error(`Erro HTTP: ${response.status}`);
            }

            const data = await response.json();
            phraseDisplay.textContent = data.frase ?? "Nenhuma frase retornada pela API.";
        } catch (error) {
            console.error("Erro ao buscar a frase:", error);
            phraseDisplay.textContent = "Ops! Nao foi possivel buscar a frase agora. Verifique a URL da API e tente novamente.";
        } finally {
            generateButton.disabled = false;
        }
    }

    generateButton.addEventListener("click", fetchMotivationalPhrase);
    fetchMotivationalPhrase();
});
