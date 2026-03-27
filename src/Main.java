//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //parte 1
        /*
        System.out.println(Math.PI);
        System.out.println(Math.pow(3,2));


        System.out.println(Matematica.PI);
        System.out.println(Matematica.pow(3,4));

        //Matematica m = new Matematica();
        //System.out.println(m.PI);
        */

        System.out.println("Némero Total: " + Cientista.nTotal);

        /*Biologo b1 = new Biologo("Pirulla", Biologos.paleontologo);
        b1.descricaoDetalahda();

        Biologo b2 = new Biologo("Renata",Biologos.micrologista);
        b2.descricaoDetalahda();

        Biologo b3 = new Biologo("João",Biologos.botanico);
        b3.descricaoDetalahda();
         */

        Cientista b1 = Cientista.criaCientista("Pirulla", "Paleontólogo");
        b1.descricaoDetalahda();

        Cientista b2 = Cientista.criaCientista("Renata", "Micrologista");
        b2.descricaoDetalahda();

        Cientista b3 = Cientista.criaCientista("Joao", "Botanico");
        b3.descricaoDetalahda();

        System.out.println("Némero Total: " + Cientista.nTotal);


        /*
        Fisico f1 = new FisicoExperimental("César");
        f1.descricaoDetalahda();
        Fisico f2 = new FisicoTeorico("Alberto");
        f2.descricaoDetalahda();
         */

        Cientista f1 = Cientista.criaCientista("César", "FisicoExperimental");
        f1.descricaoDetalahda();
        Cientista f2 = Cientista.criaCientista("Alberto", "FisicoExperimental");
        f2.descricaoDetalahda();




        System.out.println("Némero Total: " + Cientista.nTotal);


        }
    }
