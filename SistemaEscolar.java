import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas (uma nota por bimestre)
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // As notas já são médias bimestrais
        double media1bimestre = notas[0];
        double media2bimestre = notas[1];
        double media3bimestre = notas[2];
        double media4bimestre = notas[3];
        double media5bimestre = notas[4];
        double media6bimestre = notas[5];
        double media7bimestre = notas[6];
        double media8bimestre = notas[7];

        // Calculando médias semestrais (4 bimestres por semestre)
        double media1semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Calculando média final
        double mediaFinal = (media1semestre + media2semestre) / 2;

        // Exibindo resultados
        System.out.println("1º Bimestre: " + media1bimestre);
        System.out.println("2º Bimestre: " + media2bimestre);
        System.out.println("3º Bimestre: " + media3bimestre);
        System.out.println("4º Bimestre: " + media4bimestre);
        System.out.println("1º Semestre: " + media1semestre);
        System.out.println("----------------------");
        System.out.println("5º Bimestre: " + media5bimestre);
        System.out.println("6º Bimestre: " + media6bimestre);
        System.out.println("7º Bimestre: " + media7bimestre);
        System.out.println("8º Bimestre: " + media8bimestre);
        System.out.println("2º Semestre: " + media2semestre);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mediaFinal);

        scanner.close();
    }
}