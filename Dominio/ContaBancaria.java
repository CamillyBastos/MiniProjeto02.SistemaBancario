package Dominio;

public class ContaBancaria {


        private String titular;
        private int numeroConta;
        private double saldo;

        public void setTitular(String titular) {

            if (titular != null && !titular.trim().isEmpty()) {
                this.titular = titular;
            } else {
                System.out.println("Erro: nome do titular inválido!");
            }
        }

        public void setNumeroConta(int numeroConta) {

            if (numeroConta > 0) {
                this.numeroConta = numeroConta;
            } else {
                System.out.println("Erro: número da conta inválido!");
            }
        }

        public String getTitular() {
            return this.titular;
        }

        public int getNumeroConta() {
            return this.numeroConta;
        }

        public double getSaldo() {
            return this.saldo;
        }

        public void depositar(double valor) {

            if (Double.isFinite(valor) && valor > 0
                    && Double.isFinite(this.saldo + valor)) {

                this.saldo += valor;

                System.out.println("Depósito realizado com sucesso!");

            } else {
                System.out.println("Erro: valor de depósito inválido!");
            }
        }


        public void sacar(double valor) {

            if (Double.isFinite(valor) && valor > 0
                    && valor <= this.saldo) {

                this.saldo -= valor;

                System.out.println("Saque realizado com sucesso!");

            } else {
                System.out.println("Erro: saque inválido ou saldo insuficiente!");
            }
        }

        public void exibirDados() {

            System.out.println("Titular: " + this.titular);
            System.out.println("Número da conta: " + this.numeroConta);
            System.out.printf("Saldo: R$ %.2f%n", this.saldo);
        }

        public void transferir(ContaBancaria destino, double valor) {

            if (destino == null) {
                System.out.println("Erro: conta de destino inválida!");
                return;
            }

            if (destino == this) {
                System.out.println("Erro: não é possível transferir para a própria conta!");
                return;
            }

            if (!Double.isFinite(valor) || valor <= 0) {
                System.out.println("Erro: valor de transferência inválido!");
                return;
            }

            if (valor > this.saldo) {
                System.out.println("Erro: saldo insuficiente!");
                return;
            }

            if (!Double.isFinite(destino.saldo + valor)) {
                System.out.println("Erro: saldo de destino inválido!");
                return;
            }

            this.saldo -= valor;
            destino.saldo += valor;

            System.out.println("Transferência realizada com sucesso!");
        }
    }
