public class Agendamento {
    private final Cliente cliente;
    private final Horario horario;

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
