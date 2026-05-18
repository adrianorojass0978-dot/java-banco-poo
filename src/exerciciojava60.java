import javax.swing.plaf.basic.BasicRadioButtonMenuItemUI;
import java.util.ArrayList;
public class exerciciojava60 {
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList<>();
        alunos.add("adriano");
        alunos.add("joao");
        alunos.add("mariany");
        alunos.remove("joao");
        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(alunos.get(i));
        }
    }
}
