import java.util.ArrayList;

class Banco {

    private ArrayList<Conta> contas = new ArrayList<>();

    public void AddConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumConta() == numero) {
                return c;
            }
        }
        return null;
    }
    
    public boolean rmConta(int numero){

    for(int i = 0; i < contas.size(); i++){

        if(contas.get(i).getNumConta() == numero){
            contas.remove(i);
            return true;
        }
    }

    return false;
}

    public void ListaConta() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        } else {
            for (Conta c : contas) {
                System.out.println("---------------------");
                c.mostrarConta();
                System.out.println("---------------------");
            }
        }
    }
    
    public void transf (int origem, int destino, double valor){
        
        Conta cOrigem = buscarConta(origem);
        Conta cDestino = buscarConta(destino);
        
        if(cOrigem != null && cDestino != null){
            if(cOrigem.saldo >= valor){
                
                cOrigem.sacar(valor);
                cDestino.depositar(valor);
                
                System.out.println("Tranferencia realizada!");
            }else{
                System.out.println("Saldo insuficiente!");
            }
        }else{
            System.out.println("Conta não encontrada!");
        }
    }
}