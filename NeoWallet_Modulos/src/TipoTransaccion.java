public enum TipoTransaccion {
    INGRESO,
    GASTO;

    @Override
    public String toString() {
        switch (this) {
            case INGRESO: return "Ingreso";
            case GASTO:   return "Gasto";
            default:      return super.toString();
        }
    }
}