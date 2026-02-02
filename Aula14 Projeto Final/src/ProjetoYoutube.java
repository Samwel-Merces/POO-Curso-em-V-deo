public class ProjetoYoutube {
    public static void main(String[] args) throws Exception {
        Video v[] = new Video[3];
        gafanhoto g[] = new gafanhoto[30];


        v[0] = new Video("Aula 01");
        g[0] = new gafanhoto(13, "Rogerio", "M", "@Rogerio");
        

        System.out.println(v[0].toString());
        System.out.println(g[0].toString());


    }
}
