import java.util.Locale;
import java.util.Scanner;

void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de numeros que deseja ser mostrado: ");
        int N = sc.nextInt();

        double[] A = new double[N];
        double[] B = new double[N];
        double[] C = new double[N];

        System.out.println("Digite os valores do Vetor A");
        for (int i=0;i<N;i++){
            A[i] = sc.nextDouble();
        }

        System.out.println("Digite os valores do Vetor B");
        for (int i=0;i<N;i++){
            B[i] = sc.nextDouble();
        }

        for (int i=0;i<N;i++){
            C[i] = A[i] + B[i];
        }

        System.out.println("Esse e o resultado do Vetor C: ");
        for (int i=0;i<N;i++){
            System.out.println(C[i]);
        }

        sc.close();
    }