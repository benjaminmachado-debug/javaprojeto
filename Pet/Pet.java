package Pet;

public class Pet {

    
    private String nome;
    private String especie;
    protected int idade;
    protected double peso;
    public int energia;
    public int fome;
    private int felicidade;

    
    public Pet() {
          this.nome = "";
            this.especie = "";
          this.idade = 0;
            this.peso = 0;
          this.energia = 100;
            this.fome = 100;
          this.felicidade = 100;
    }

    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        this.fome = fome;
    }

    public int getFelicidade() {
        return felicidade;
    }

    public void setFelicidade(int felicidade) {
        this.felicidade = felicidade;
    }

    // ===== Métodos do sistema =====

    public void alimentar() {
        fome = fome + 20;
        energia = energia - 5;

        if (fome > 100) {
            fome = 100;
        }
        if (energia < 0) {
            energia = 0;
        }

        System.out.println(nome + " foi alimentado!");
    }

    public void brincar() {
        felicidade = felicidade + 20;
        energia = energia - 15;
        fome = fome - 10;

        if (felicidade > 100) {
            felicidade = 100;
        }
        if (felicidade < 0) {
            felicidade = 0;
        }

        if (energia > 100) {
            energia = 100;
        }
        if (energia < 0) {
            energia = 0;
        }

        if (fome > 100) {
            fome = 100;
        }
        if (fome < 0) {
            fome = 0;
        }

        System.out.println(nome + " brincou bastante!");
    }

    public void dormir() {
        energia = energia + 30;
        fome = fome + 10;

        if (energia > 100) {
            energia = 100;
        }
        if (fome > 100) {
            fome = 100;
        }

        System.out.println(nome + " dormiu e descansou!");
    }

    public void verificarEstado() {
        if (felicidade >= 70) {
            System.out.println("Estado: Muito feliz");
        } else if (felicidade >= 40) {
            System.out.println("Estado: Feliz");
        } else {
            System.out.println("Estado: Triste");
        }

        if (energia < 20) {
            System.out.println("O pet está cansado!");
        }
    }

    public void calcularBanho() {
        double valor = 0;

        if (peso <= 5) {
            valor = 30.0;
        } else if (peso <= 10) {
            valor = 45.0;
        } else {
            valor = 60.0;
        }

        System.out.println("O valor do banho é: R$ " + valor);
    }

    public void verificarSaude() {
        if (idade < 15 && peso > 1 && energia >= 30 && fome >= 30) {
            System.out.println("O pet está saudável!");
        } else {
            System.out.println("O pet NÃO está saudável!");
        }
    }

    public void mostrarFicha() {
            System.out.println("===== FICHA DO PET =====");
         System.out.println("Nome: " + nome);
            System.out.println("Espécie: " + especie);
         System.out.println("Idade: " + idade);
            System.out.println("Peso: " + peso);
         System.out.println("Energia: " + energia);
            System.out.println("Fome: " + fome);
         System.out.println("Felicidade: " + felicidade);
                verificarEstado();
    }
}