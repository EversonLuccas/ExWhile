public class RepeticaoMudancaFluxo {
    public static void main(String[] args) {
        int cc = 0;
        while (cc <= 10) {
            cc++;
            if (cc == 2 || cc == 9) {
                continue;
            }
            System.out.println("Pular " + cc);

        }
    }
}