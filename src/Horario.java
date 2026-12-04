    import java.time.LocalDate;
    import java.time.LocalTime;
    import java.time.LocalDateTime;
    import java.time.format.DateTimeFormatter;
    import java.time.format.ResolverStyle;

    public class Horario {

        private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        private static final DateTimeFormatter FORMAT_TIME = DateTimeFormatter.ofPattern("HH:mm");

        private LocalDate date;
        private LocalTime time;

        public Horario(String date, String time){
            setDate(LocalDate.parse(date, FORMAT_DATE));
            setTime(LocalTime.parse(time, FORMAT_TIME));
        }

        public LocalDate getDate(){
            return date;
        }

        public void setDate(LocalDate date){
            verificaDateTime(date, this.time);
            this.date = date;
        }

        public LocalTime getTime(){
            return time;
        }

        public void setTime(LocalTime time){
            verificaDateTime(this.date, time);
            this.time = time;
        }

        public void imprime(){
            System.out.println();
            System.out.println("Dia:     "+date.format(FORMAT_DATE));
            System.out.println("Horário: "+time.format(FORMAT_TIME));
        }

        private void verificaDateTime(LocalDate date, LocalTime time){
            if ((date != null && time != null) && LocalDateTime.of(date, time).isBefore(LocalDateTime.now()))
                throw new IllegalArgumentException("Não é possível marcar horário em uma data/horário que já passou!");
        }
    }
