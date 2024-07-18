public class ColunaSom {

    private int potencia;
    private boolean estado;

    public ColunaSom() {

    }

    public ColunaSom(int potencia, boolean estado) {
        this.potencia = potencia;
        this.estado = estado;
    }

    public ColunaSom(ColunaSom colunaSom) {
        this.potencia = colunaSom.potencia;
        this.estado = colunaSom.estado;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}

