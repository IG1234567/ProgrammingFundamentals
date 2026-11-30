package task8_2;

// Bendrinė klasė leidžia masyve saugoti pasirinkto tipo reikšmes.
public class OMasyvas<T> {
    // Čia saugomos masyvo reikšmės.
    private final T[] elements;

    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        // Neleidžiame sukurti neigiamo dydžio masyvo.
        if (size < 0) {
            throw new IllegalArgumentException("Array size cannot be negative.");
        }
        // Java neleidžia tiesiogiai sukurti bendrinio T tipo masyvo.
        elements = (T[]) new Object[size];
    }

    // Įrašom reikšmę į nurodytą poziciją.
    public void set(int index, T value) throws Exception {
        checkIndex(index);
        elements[index] = value;
    }

    // Grąžinam reikšmę iš nurodytos pozicijos.
    public T get(int index) throws Exception {
        checkIndex(index);
        return elements[index];
    }

    // Patikrinam, ar indeksas patenka į masyvo ribas.
    private void checkIndex(int index) throws Exception {
        if (index < 0 || index >= elements.length) {
            throw new Exception("Index out of bounds: " + index);
        }
    }

    @Override
    public String toString() {
        // Sudarom tekstą su kiekvieno elemento indeksu ir reikšme.
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < elements.length; i++) {
            // Tarp elementų įterpiam skirtuką, bet ne prieš pirmą elementą.
            if (i > 0) {
                result.append(", ");
            }
            result.append(i).append("=>\"").append(elements[i]).append('"');
        }
        return result.append(']').toString();
    }
}
