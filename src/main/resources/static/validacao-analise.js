
document.addEventListener('DOMContentLoaded', function() {
    
    const form = document.querySelector('form[action$="/salvarAnalise"]');
    
    const MIN_COMENTARIO_LENGTH = 15; // Mínimo de caracteres para Comentario
    const MAX_COMENTARIO_LENGTH = 150; // Máximo de caracteres para Comentario 

    if (form) {
        form.addEventListener('submit', function(event) {
            
            event.preventDefault(); 
            
            // 2. Obter os valores dos campos
            const livroId = document.getElementById('livro').value.trim();
            const notaString = document.getElementById('nota').value.trim();
            const comentario = document.getElementById('comentario').value.trim();
            
            let isValid = true;
            let errorMessage = '';

            // --- Regras de Validação ---

            // 3.1. Validação do Livro (Select)
            if (livroId === '' || livroId === '0') {
                errorMessage += 'Selecione um "Livro" para a análise.\n';
                isValid = false;
            }

            // 3.2. Validação da Nota (Obrigatória e Numérica)
            const nota = parseFloat(notaString);
            
            if (notaString === '') {
                errorMessage += 'O campo "Nota" é obrigatório.\n';
                isValid = false;
            } else if (isNaN(nota)) {
                errorMessage += 'A "Nota" deve ser um valor numérico válido (ex: 4.5).\n';
                isValid = false;
            } else if (nota < 0.0 || nota > 5.0) {
                errorMessage += 'A "Nota" deve estar entre 0.0 e 5.0.\n';
                isValid = false;
            }

            // 3.3. Validação do Comentário (Obrigatório, Mínimo e MÁXIMO)
            if (comentario.length === 0) {
                errorMessage += 'O "Comentário" é obrigatório.\n';
                isValid = false;
            } else if (comentario.length < MIN_COMENTARIO_LENGTH) {
                errorMessage += `O "Comentário" deve ter pelo menos ${MIN_COMENTARIO_LENGTH} caracteres.\n`;
                isValid = false;
            } else if (comentario.length > MAX_COMENTARIO_LENGTH) { // NOVA VALIDAÇÃO MÁXIMA
                errorMessage += `O "Comentário" não pode exceder ${MAX_COMENTARIO_LENGTH} caracteres (Atualmente: ${comentario.length}).\n`;
                isValid = false;
            }

            // --- Resultado da Validação ---
            
            if (isValid) {
                this.submit(); 
            } else {
                alert('Erro(s) de validação na Análise:\n\n' + errorMessage);
            }
        });
    }
});