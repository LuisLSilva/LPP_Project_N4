public class MicroOndas extends Electrodomestico{

    private int potencia;
    private int tempoFuncionamento;


    public MicroOndas(){
        super();

    }

    public MicroOndas(String marca, int potenciaMax, boolean estado, int potencia, int tempoFuncionamento) {
        super(marca, potenciaMax, estado);
        this.potencia = potencia;
        this.tempoFuncionamento = tempoFuncionamento;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public int getTempoFuncionamento() {
        return tempoFuncionamento;
    }

    public void setTempoFuncionamento(int tempoFuncionamento) {
        this.tempoFuncionamento = tempoFuncionamento;
    }

    @Override
    public int consumo(){

        if(!super.isEstado()){
            return 0;
        }else{
            return this.potencia * tempoFuncionamento;
        }
    }

    @Override
    public String toString() {
        return "MicroOndas{" +
                "potencia=" + potencia +
                ", tempoFuncionamento=" + tempoFuncionamento +
                '}';
    }
}
