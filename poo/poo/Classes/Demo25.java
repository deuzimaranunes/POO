public class Demo25 {
    public static void main(String[] args) {
        Q25 aluno = new Q25(2322323, "MARIA", 6.5, 6.0, 2.5);
        System.out.println("Media: " + aluno.media());
        System.out.printf("Aluno precisa tirar: %2f na prova final", aluno.provaFinal());
    }
}
