package listarraylist;

import java.util.ArrayList;
import java.util.List;

public class PracticaList {

    List<Integer> miListaList = new ArrayList();
    ArrayList<Integer> miListaArrayList = new ArrayList();

    public PracticaList() {
        for (int i = 0; i < 12; ++i) {
            this.miListaList.add(i);
            this.miListaArrayList.add(i);
        }

        this.miListaList.remove(2);
        this.miListaArrayList.clear();
        this.miListaList.set(6, 69);
    }
    
    public void mostrarInformacionListas() {
      System.out.println("List tiene " + this.miListaList.size() + " elementos");
      System.out.println("ArrayList tiene " + this.miListaArrayList.size() + " elementos");

      int i;
      for(i = 0; i < this.miListaList.size(); ++i) {
         System.out.println("miListaList[" + i + "]: " + this.miListaList.get(i));
      }

      for(i = 0; i < this.miListaArrayList.size(); ++i) {
         System.out.println("miListaArrayList[" + i + "]: " + this.miListaArrayList.get(i));
      }

   }

}
