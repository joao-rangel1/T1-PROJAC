import java.util.Scanner;

public class main {
    
    static long operacoes1;
    static long operacoes2;
    
    // ============ MÉTODO 1: RECURSIVO (FORÇA BRUTA) ============
    public static String lcsRecursivo(String text1, String text2, int i, int j) {
        operacoes1++;
        
        if (i == 0 || j == 0) {
            return "";
        }
        
        if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
            return lcsRecursivo(text1, text2, i - 1, j - 1) + text1.charAt(i - 1);
        } else {
            String left = lcsRecursivo(text1, text2, i - 1, j);
            String right = lcsRecursivo(text1, text2, i, j - 1);
            return left.length() > right.length() ? left : right;
        }
    }
    
    // ============ MÉTODO 2: PROGRAMAÇÃO DINÂMICA ============
    public static String lcsDinamica(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                operacoes2++;
                
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        // Reconstruir a sequência (otimizado)
        StringBuilder result = new StringBuilder();
        int i = m, j = n;
        
        while (i > 0 && j > 0) {
            operacoes2++;
            
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                result.insert(0, text1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        
        return result.toString();
    }
    
    // ============ EXECUTAR E EXIBIR RESULTADOS ============
    public static void executarMetodo(int metodo, String text1, String text2) {
        long tempoExecucao;
        String resultado;
        
        if (metodo == 1) {
            operacoes1 = 0;
            long inicio = System.nanoTime();
            resultado = lcsRecursivo(text1, text2, text1.length(), text2.length());
            long fim = System.nanoTime();
            tempoExecucao = fim - inicio;
            
            exibirResultado(1, resultado, tempoExecucao, operacoes1);
        } else {
            operacoes2 = 0;
            long inicio = System.nanoTime();
            resultado = lcsDinamica(text1, text2);
            long fim = System.nanoTime();
            tempoExecucao = fim - inicio;
            
            exibirResultado(2, resultado, tempoExecucao, operacoes2);
        }
    }
    
    public static void exibirResultado(int metodo, String resultado, long tempo, long operacoes) {
        String nomeMet = (metodo == 1) ? "RECURSIVO (FORCA BRUTA)" : "PROGRAMACAO DINAMICA";
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  METODO " + metodo + ": " + nomeMet);
        System.out.println("=".repeat(50));
        System.out.println("LCS encontrado: " + resultado);
        System.out.println("Tamanho LCS: " + resultado.length());
        System.out.println("-".repeat(50));
        System.out.println("Tempo de execucao: " + (tempo / 1_000_000.0) + " ms");
        System.out.println("Tempo total: " + tempo + " ns");
        System.out.println("Interacoes: " + operacoes);
        System.out.println("=".repeat(50));
    }
    
    public static void compararMetodos(String text1, String text2) {
        System.out.println("\n\n");
        System.out.println("*".repeat(50));
        System.out.println("ENTRADA");
        System.out.println("*".repeat(50));
        System.out.println("String 1: " + text1);
        System.out.println("String 2: " + text2);
        System.out.println("*".repeat(50));
        
        if (text1.length() <= 12 && text2.length() <= 12) {
            executarMetodo(1, text1, text2);
        } else {
            System.out.println("\nMetodo 1 (Recursivo) foi pulado - strings muito grandes!");
        }
        
        executarMetodo(2, text1, text2);
        
        System.out.println("\n" + "*".repeat(50));
        System.out.println("COMPARACAO FINAL");
        System.out.println("*".repeat(50));
        
        if (text1.length() <= 12 && text2.length() <= 12) {
            System.out.println("Metodo 1 (Recursivo):      " + operacoes1 + " interacoes");
            System.out.println("Metodo 2 (Dinamica):       " + operacoes2 + " interacoes");
            System.out.println("Diferenca: " + (operacoes1 - operacoes2) + " operacoes");
            System.out.println("\nO metodo DINAMICO eh muito mais eficiente!");
        } else {
            System.out.println("Metodo 2 (Dinamica):       " + operacoes2 + " interacoes");
        }
        
        System.out.println("*".repeat(50));
    }
    
    public static void mostrarMenu() {
        System.out.println("\n\nMENU - CALCULO DE LCS");
        System.out.println("1 - Metodo Recursivo (Forca Bruta)");
        System.out.println("2 - Metodo Programacao Dinamica");
        System.out.println("3 - Comparar ambos os metodos");
        System.out.println("4 - Entrar com strings customizadas");
        System.out.println("0 - Sair");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String text1 = "abcde";
        String text2 = "ace";
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            System.out.print("\nEscolha uma opcao: ");
            
            if (!scanner.hasNextLine()) {
                break;
            }
            
            String opcao = scanner.nextLine().trim();
            
            if (opcao.isEmpty()) {
                System.out.println("Opcao invalida!");
                continue;
            }
            
            switch (opcao) {
                case "1":
                    if (text1.length() <= 12 && text2.length() <= 12) {
                        executarMetodo(1, text1, text2);
                    } else {
                        System.out.println("Strings muito grandes para recursao!");
                    }
                    break;
                    
                case "2":
                    executarMetodo(2, text1, text2);
                    break;
                    
                case "3":
                    compararMetodos(text1, text2);
                    break;
                    
                case "4":
                    System.out.print("Digite a primeira string: ");
                    text1 = scanner.nextLine();
                    System.out.print("Digite a segunda string: ");
                    text2 = scanner.nextLine();
                    System.out.println("Strings atualizadas!");
                    break;
                    
                case "0":
                    System.out.println("\nAte logo!");
                    continuar = false;
                    break;
                    
                default:
                    System.out.println("Opcao invalida!");
            }
        }
        
        scanner.close();
    }
}
