public class Agendamento {
    private Cliente cliente;
    private Horario horario;

    public Agendamento(Horario horario, Cliente cliente){
        this.horario = horario;
        this.cliente = cliente;
    }

    public void imprime(){
        horario.imprime();
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Tel:     " + cliente.getNum());
    }
}
