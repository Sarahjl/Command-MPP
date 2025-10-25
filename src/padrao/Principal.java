package padrao;

public class Principal {

    public static void main(String[] args) {
        
        Luz luz = new Luz();
        Command ligar = new LigarLuzCommand(luz);
        Command desligar = new DesligarLuzCommand(luz);
        
        ControleRemoto controle = new ControleRemoto();
        
        controle.setCommand(ligar);
        controle.apertarBotao(); //luz ligada
        
        controle.setCommand(desligar);
        controle.apertarBotao(); //luz desligada
        
        luz.ligar();
        luz.desligar();
    }
    
}
