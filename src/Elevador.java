public class Elevador {
    private int andar = 1;
    private boolean porta = true;
    private int andarMaximo = 10;

    public int getAndar()
    {
        return andar;
    }

    public void subirAndar()
    {
        if (!this.porta && this.andar < this.andarMaximo)
        {
            this.andar++;
            System.out.println("Você está no andar: " + this.andar);
        }
        else if (this.porta){System.out.println("A porta está aberta, feche para se movimentar");}
        else {System.out.println("Não existem andares acima do 10");}
    }

    public void descerAndar()
    {
        if (!this.porta && this.andar > 1)
        {
            this.andar--;
            System.out.println("Você está no andar: " + this.andar);
        }
        else if (this.porta){System.out.println("A porta está aberta, feche para se movimentar");}
        else {System.out.println("Não existem andares abaixo do 1");}
    }

    public boolean getPorta()
    {
        return this.porta;
    }

    public void fechaPorta()
    {
        if (this.porta)
        {
            this.porta = false;
            System.out.println("A porta foi fechada");
        }
        else
        {
            System.out.println("A porta já está fechada");
        }
    }

    public void abrePorta()
    {
        if (!this.porta)
        {
            this.porta = true;
            System.out.println("A porta foi aberta");
        }
        else
        {
            System.out.println("A porta já está aberta");
        }
    }
}
