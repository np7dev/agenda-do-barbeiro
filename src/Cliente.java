public class Cliente {

    private static final String REGEX_TEL = "^(\\(\\d{2}\\)|\\d{2}) ?9 ?\\d{4}-?\\d{4}$";
    private static final String REGEX_NOME = "^[\\p{L}]+([ '-][\\p{L}]+)*$";

    private String nome, numTel;

    public Cliente(String nome, String numTel){
        setNome(nome);
        setNum(numTel);
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        nome = nome.trim();
        if (nome.matches(REGEX_NOME))
            this.nome = formatNome(nome);
        else
            throw new IllegalArgumentException("Nome inválido!");
    }

    public String getNum(){
        return formatTel();
    }

    public void setNum(String numTel){
        if(numTel.matches(REGEX_TEL))
            this.numTel = numTel;
        else
            throw new IllegalArgumentException("Número inválido!");
    }

    private String formatTel(){
        String numero = numTel.replaceAll("\\D", "");

        return String.format("(%s) %s-%s",
                numero.substring(0,2),
                numero.substring(2,7),
                numero.substring(7,11)
        );
    }

    private String formatNome(String nome){
        StringBuilder result = new StringBuilder();
        boolean upperNext = true;

        for (char c : nome.toCharArray()){
            if (upperNext)
                result.append(Character.toUpperCase(c));
            else
                result.append(Character.toLowerCase(c));

            upperNext = (c == ' ' || c == '\'' || c == '-');
        }

        return result.toString();
    }
}
