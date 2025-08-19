import br.com.dio.desafio.dominio.*;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
Curso curso1 = new Curso();
curso1.setTitulo("Curso java");
curso1.setDescricao("Curso java de POO");
curso1.setCargaHoraria(8);

Curso curso2 = new Curso();
curso2.setTitulo("Curso javascript");
curso2.setDescricao("Curso javascript variaveis");
curso2.setCargaHoraria(8);

Mentoria mentoria1 = new Mentoria();
mentoria1.setTitulo("Mentoria java");
mentoria1.setDescricao("Para 20 alunos");
mentoria1.setData(LocalDate.now());

       /* System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria1); */

        Bootcamp bootcamp1 = new Bootcamp();
        bootcamp1.setNome("Bootcamp Java developer");
        bootcamp1.setDescricao("Bootcamp Java developer junior");
        bootcamp1.getConteudos().add(curso1);
        bootcamp1.getConteudos().add(curso2);
        bootcamp1.getConteudos().add(mentoria1);

        Dev devWes = new Dev();
        devWes.setNome("Dev Wes");
        devWes.inscreverBootcamp(bootcamp1);
        System.out.println("Conteúdos inscritos wes: "+ devWes.getConteudosInscritos());
        devWes.progredir();
        System.out.println("----------");
        System.out.println("Conteúdos inscritos wes: "+ devWes.getConteudosInscritos());
        System.out.println("XP ATUAL: " + devWes.calcularXp());

        System.out.println("----------");

        Dev devBob = new Dev();
        devBob.setNome("Dev Bob");
        devBob.inscreverBootcamp(bootcamp1);
        System.out.println("Conteúdos inscritos bob: "+ devBob.getConteudosInscritos());
        devBob.progredir();
        devBob.progredir();
        devBob.progredir();
        System.out.println("----------");
        System.out.println("Conteúdos inscritos bob: "+ devBob.getConteudosInscritos());
        System.out.println("Conteúdos concluídos bob: "+ devBob.getConteudosConcluidos());
        System.out.println("XP ATUAL: " + devBob.calcularXp());

    }
}