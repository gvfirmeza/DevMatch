# DevMatch 🎯

## Views Utilizadas

- **ImageView**: Logo da aplicação e ícones dos perfis
- **TextView**: Títulos, perguntas e descrições dos perfis
- **Button**: Botões de navegação, compartilhamento e refazer quiz
- **RadioButton**: Opções de resposta única na primeira pergunta
- **RadioGroup**: Agrupamento das opções de resposta da primeira pergunta
- **Spinner**: Dropdown de seleção de ferramentas favoritas
- **CheckBox**: Opções de múltipla escolha na terceira pergunta
- **CardView**: Cards com design moderno e limpo para as perguntas
- **ConstraintLayout**: Layout principal das telas
- **LinearLayout**: Layout interno dos cards

## Intent Implícita Implementada

**ACTION_SEND**: Permite ao usuário compartilhar o resultado do quiz em aplicativos de mensagens, redes sociais ou e-mail. O texto compartilhado é: "Meu perfil dev é '[PERFIL]'! Descubra o seu no DevMatch."

## Fragment Implementado

**ResultFragment**: Fragment que exibe o resultado final do quiz dentro da ResultActivity. Mostra:
- Ícone do perfil identificado
- Nome do perfil
- Descrição detalhada do perfil
- Botão para compartilhar resultado
- Botão para refazer o quiz

## Estrutura do Aplicativo

### Total de Telas: 5

1. **WelcomeActivity**: Tela inicial com logo animado e botão para iniciar o quiz
2. **Question1Activity**: Primeira pergunta com RadioButtons (5 opções de preferências)
3. **Question2Activity**: Segunda pergunta com Spinner (7 ferramentas diferentes)
4. **Question3Activity**: Terceira pergunta com CheckBoxes (5 irritações comuns)
5. **ResultActivity**: Tela de resultado que hospeda o ResultFragment

## Sistema de Pontuação

O aplicativo utiliza um sistema de pontuação inteligente:
- Cada resposta adiciona pontos para diferentes perfis
- A primeira pergunta define a direção principal (3 pontos)
- A segunda pergunta reforça ou diversifica os pontos (2 pontos)
- A terceira pergunta adiciona pontos secundários (1-2 pontos)
- O perfil com maior pontuação final é exibido como resultado
