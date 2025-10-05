
document.addEventListener('DOMContentLoaded', function() {
    
    const form = document.querySelector('form[action$="/salvar"]'); 
    const MAX_LENGTH = 50; // Limite de caracteres para Título, Diretor e Gênero
    const MIN_SINOPSE_LENGTH = 10; // Limite MÍNIMO de caracteres para Sinopse 
    const MAX_SINOPSE_LENGTH = 150; // Limite MÁXIMO de caracteres para Sinopse

    if (form) {
        form.addEventListener('submit', function(event) {
            
            event.preventDefault(); 
            
            // 3. Obter os valores dos campos
            const titulo = document.getElementById('titulo').value.trim();
            const diretor = document.getElementById('diretor').value.trim();
            const genero = document.getElementById('genero').value.trim();
            const anoLancamento = document.getElementById('anoLancamento').value.trim();
            const sinopse = document.getElementById('sinopse').value.trim();
            
            let isValid = true;
            let errorMessage = '';

            function validateField(value, fieldName) {
                if (value === '') {
                    errorMessage += `O campo "${fieldName}" é obrigatório.\n`;
                    isValid = false;
                } else if (value.length > MAX_LENGTH) {
                    errorMessage += `O "${fieldName}" não pode exceder ${MAX_LENGTH} caracteres (Atualmente: ${value.length}).\n`;
                    isValid = false;
                }
            }

            // 3.1. Validação de Título, Diretor e Gênero (Obrigatórios e Limite)
            validateField(titulo, 'Título');
            validateField(diretor, 'Diretor');
            validateField(genero, 'Gênero');

            // 3.2. Validação de Ano de Lançamento (Número e Limites)
            const ano = parseInt(anoLancamento, 10);
            const anoAtual = new Date().getFullYear();

            if (anoLancamento === '') {
                errorMessage += 'O campo "Ano de Lançamento" é obrigatório.\n';
                isValid = false;
            } else if (isNaN(ano) || ano < 1895 || ano > anoAtual) {
                errorMessage += `O "Ano de Lançamento" deve ser um número válido entre 1895 e ${anoAtual}.\n`;
                isValid = false;
            }
            
            // 3.3. Validação de Sinopse (Obrigatório, Mínimo e MÁXIMO)
            if (sinopse.length === 0) {
                errorMessage += 'A "Sinopse" é obrigatória.\n';
                isValid = false;
            } else if (sinopse.length < MIN_SINOPSE_LENGTH) {
                errorMessage += `A "Sinopse" deve ter pelo menos ${MIN_SINOPSE_LENGTH} caracteres.\n`;
                isValid = false;
            } else if (sinopse.length > MAX_SINOPSE_LENGTH) { // NOVA VALIDAÇÃO
                errorMessage += `A "Sinopse" não pode exceder ${MAX_SINOPSE_LENGTH} caracteres (Atualmente: ${sinopse.length}).\n`;
                isValid = false;
            }
            

            // --- Resultado da Validação ---
            
            if (isValid) {
                this.submit(); 
            } else {
                alert('Erro(s) de validação:\n\n' + errorMessage);
            }
        });
    }
});