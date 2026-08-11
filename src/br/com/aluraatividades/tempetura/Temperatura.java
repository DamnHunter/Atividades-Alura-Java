package br.com.aluraatividades.tempetura;

public class Temperatura {
    private String local;
    private double temperaturaAtual;

    public void setLocal (String local){
        this.local = local;
    }

    public String getLocal (){
        return local;
    }

    public void setTemperaturaAtual( double temperaturaAtual){
        this.temperaturaAtual = temperaturaAtual;
    }

    public double getTemperaturaAtual (){
        return temperaturaAtual;
    }

    public void statusLocal(){
        System.out.println("Local: " + local + "; Temperatura atual: " + temperaturaAtual + "°c");
        if(temperaturaAtual > 37.5){
            System.out.println("Alerta! Temperatura excedeu seu limte");
        }
    }
}
