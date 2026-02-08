import java.util.*;

public class TareaComplejidad {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        imprimirBannerPrincipal();
        
        System.out.println("#############################################################");
        System.out.println("#  BIENVENIDO AL SISTEMA DE ANÁLISIS                        #");
        System.out.println("#############################################################");
        System.out.println("1. Análisis de búsqueda y ordenamiento (Matriz 1000x1000)");
        System.out.println("2. Comparación de eficiencia (Fibonacci)");
        
        presionarEnter();

        // --- EJECUCIÓN ACTIVIDAD 1 ---
        ejecutarActividad1();

        presionarEnter();

        // --- EJECUCIÓN ACTIVIDAD 2 ---
        ejecutarActividad2();

        imprimirEncabezado("FIN DEL PROGRAMA");
        scanner.close();
    }

    // =================================================================================
    // ACTIVIDAD 1: MATRIZ, BÚSQUEDA Y ORDENAMIENTO
    // =================================================================================
    public static void ejecutarActividad1() {
        imprimirEncabezado("ACTIVIDAD 1: ORDENAMIENTO Y BÚSQUEDA");

        // 1. Generar Matriz
        int filas = 1000;
        int cols = 1000;
        int nTotal = filas * cols;
        int[][] matriz = new int[filas][cols];
        int[] arregloPlano = new int[nTotal]; // Aplanamos para ordenar
        Random rand = new Random();
        int k = 0;

        System.out.println("[*] Generando matriz de " + filas + "x" + cols + " (" + nTotal + " elementos)...");
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                // Números entre -50,000 y 50,000
                int num = rand.nextInt(100001) - 50000;
                matriz[i][j] = num;
                arregloPlano[k++] = num;
            }
        }
        System.out.println("[OK] Matriz generada.\n");

        // --- 1.B: ORDENAMIENTO ---
        System.out.println("#############################################################");
        System.out.println("#       COMPARATIVA DE ALGORITMOS DE ORDENAMIENTO           #");
        System.out.println("#############################################################");
        System.out.printf("%-20s | %-15s | %-20s%n", "Algoritmo", "Tiempo", "Complejidad Est.");
        System.out.println("-------------------------------------------------------------");

        // 1. Merge Sort
        int[] arrMerge = arregloPlano.clone();
        long inicio = System.nanoTime();
        mergeSort(arrMerge, 0, arrMerge.length - 1);
        long fin = System.nanoTime();
        imprimirResultadoTabla("Merge Sort", fin - inicio, "O(n log n)");

        // 2. Shell Sort
        int[] arrShell = arregloPlano.clone();
        inicio = System.nanoTime();
        shellSort(arrShell);
        fin = System.nanoTime();
        imprimirResultadoTabla("Shell Sort", fin - inicio, "O(n (log n)^2)");

        // 3. Counting Sort
        int[] arrCount = arregloPlano.clone();
        inicio = System.nanoTime();
        countingSort(arrCount);
        fin = System.nanoTime();
        imprimirResultadoTabla("Counting Sort", fin - inicio, "O(n + k)");

        // 4. Radix Sort
        int[] arrRadix = arregloPlano.clone();
        inicio = System.nanoTime();
        radixSort(arrRadix);
        fin = System.nanoTime();
        imprimirResultadoTabla("Radix Sort", fin - inicio, "O(nk)");

        // NOTA IMPORTANTE: Bubble e Insertion son O(n^2).
        System.out.println("-------------------------------------------------------------");
        System.out.println("(!) NOTA: Bubble e Insertion Sort se ejecutan con una muestra");
        System.out.println("    reducida (10,000 datos) para evitar colgar el sistema.");
        
        int muestraSize = 10000;
        int[] arrBubble = Arrays.copyOf(arregloPlano, muestraSize);
        inicio = System.nanoTime();
        bubbleSort(arrBubble);
        fin = System.nanoTime();
        imprimirResultadoTabla("Bubble Sort (10k)", fin - inicio, "O(n^2) ¡Lento!");

        int[] arrInsert = Arrays.copyOf(arregloPlano, muestraSize);
        inicio = System.nanoTime();
        insertionSort(arrInsert);
        fin = System.nanoTime();
        imprimirResultadoTabla("Insertion Sort (10k)", fin - inicio, "O(n^2) ¡Lento!");
        System.out.println("-------------------------------------------------------------");

        // --- 1.A: BÚSQUEDA ---
        System.out.println("\n#############################################################");
        System.out.println("#                 ANÁLISIS DE BÚSQUEDA                      #");
        System.out.println("#############################################################");
        int x = rand.nextInt(10000) - 5000; // Número a buscar
        System.out.println("Buscando número: " + x + " y su opuesto " + (-x));
        System.out.printf("%-20s | %-15s | %-30s%n", "Método", "Tiempo (ns)", "Resultado");
        System.out.println("---------------------------------------------------------------------------");

        // Búsqueda Secuencial (Arreglo original desordenado)
        inicio = System.nanoTime();
        int idxSec = busquedaSecuencial(arregloPlano, x);
        fin = System.nanoTime();
        System.out.printf("%-20s | %-15d | %s%n", "Secuencial", (fin - inicio), (idxSec != -1 ? "Encontrado pos " + idxSec : "No encontrado"));

        // Búsqueda Binaria (Usamos el arreglo ordenado arrMerge)
        inicio = System.nanoTime();
        int idxBin = busquedaBinaria(arrMerge, x);
        fin = System.nanoTime();
        System.out.printf("%-20s | %-15d | %s%n", "Binaria (Ord)", (fin - inicio), (idxBin != -1 ? "Encontrado pos " + idxBin : "No encontrado"));

        // Búsqueda Interpolación (Usamos arreglo ordenado)
        inicio = System.nanoTime();
        int idxInt = busquedaInterpolacion(arrMerge, x);
        fin = System.nanoTime();
        System.out.printf("%-20s | %-15d | %s%n", "Interpolación (Ord)", (fin - inicio), (idxInt != -1 ? "Encontrado pos " + idxInt : "No encontrado"));

        System.out.println("\n[Diferencias]:");
        System.out.println("- Secuencial O(n): Lenta, pero funciona en datos desordenados.");
        System.out.println("- Binaria O(log n): Muy rápida, divide el espacio a la mitad, requiere orden.");
        System.out.println("- Interpolación O(log log n): La más rápida si los datos tienen distribución uniforme.");
    }

    // =================================================================================
    // ACTIVIDAD 2: COMPARACIÓN DE EFICIENCIA (FIBONACCI)
    // =================================================================================
    public static void ejecutarActividad2() {
        imprimirEncabezado("ACTIVIDAD 2: OPTIMIZACIÓN DE CÓDIGO (FIBONACCI)");
        
        System.out.println("Este ejercicio demuestra la diferencia entre una solución O(2^n) y una O(n).");
        System.out.print("Ingrese el número de Fibonacci a calcular (Recomendado 20-45): ");
        
        int n = 0;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Usando n = 40 por defecto.");
            n = 40;
        }

        System.out.println("\nCalculando Fibonacci(" + n + ")...");
        System.out.println("#############################################################");

        // 1. Solución Optimizada (Iterativa)
        long inicio = System.nanoTime();
        long resOpt = fibonacciOptimizado(n);
        long fin = System.nanoTime();
        System.out.println(">>> Solución Optimizada (Iterativa) O(n)");
        System.out.println("    Resultado: " + resOpt);
        System.out.println("    Tiempo:    " + (fin - inicio) + " nanosegundos");

        System.out.println("\n#############################################################");

        // 2. Solución Genérica (Recursiva)
        System.out.println(">>> Solución Genérica (Recursiva) O(2^n)");
        if (n > 50) {
            System.out.println("(!) OMITIDO: Calcular recursivo para n > 50 tomaría demasiado tiempo.");
        } else {
            System.out.println("    Calculando... (Esto puede tardar si n > 40)");
            inicio = System.nanoTime();
            long resGen = fibonacciRecursivo(n);
            fin = System.nanoTime();
            System.out.println("    Resultado: " + resGen);
            System.out.println("    Tiempo:    " + (fin - inicio) / 1e6 + " milisegundos");
        }
    }

    // =================================================================================
    // ALGORITMOS DE BÚSQUEDA
    // =================================================================================
    
    public static int busquedaSecuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    public static int busquedaBinaria(int[] arr, int x) {
        int inicio = 0, fin = arr.length - 1;
        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            if (arr[medio] == x) return medio;
            if (arr[medio] < x) inicio = medio + 1;
            else fin = medio - 1;
        }
        return -1;
    }

    public static int busquedaInterpolacion(int[] arr, int x) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {
            if (lo == hi) {
                if (arr[lo] == x) return lo;
                return -1;
            }
            if (arr[hi] == arr[lo]) return (arr[lo] == x) ? lo : -1;
            
            int pos = lo + (int) (((double)(hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));
            
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) lo = pos + 1;
            else hi = pos - 1;
        }
        return -1;
    }

    // =================================================================================
    // ALGORITMOS DE ORDENAMIENTO
    // =================================================================================

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap)
                    arr[j] = arr[j - gap];
                arr[j] = temp;
            }
        }
    }

    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];
        for (int i = 0; i < arr.length; i++) count[arr[i] - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void radixSort(int[] arr) {
        if (arr.length == 0) return;
        int min = Arrays.stream(arr).min().getAsInt();
        if (min < 0) {
            for (int i = 0; i < arr.length; i++) arr[i] -= min;
        }
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSortForRadix(arr, exp);
        }
        if (min < 0) {
            for (int i = 0; i < arr.length; i++) arr[i] += min;
        }
    }

    private static void countSortForRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    // =================================================================================
    // ALGORITMOS FIBONACCI
    // =================================================================================

    public static long fibonacciRecursivo(int n) {
        if (n <= 1) return n;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    public static long fibonacciOptimizado(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1, c;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    // =================================================================================
    // UTILIDADES DE INTERFAZ Y DISEÑO
    // =================================================================================
    
    // Método para imprimir el título con letras formadas por espacios vacíos
public static void imprimirBannerPrincipal() {

    System.out.println("********************************************************************");
    System.out.println("********************************************************************");

    System.out.println("████████████  ██████████   ██████████   ██████████   ██████████");
    System.out.println("     ████      ███    ███   ███    ███   ███         ███    ███");
    System.out.println("     ████      ███    ███   ███    ███   ███         ███    ███");
    System.out.println("     ████      ██████████   ██████████   ████████    ██████████");
    System.out.println("     ████      ███    ███   ███  ███     ███         ███    ███");
    System.out.println("     ████      ███    ███   ███   ███    ███         ███    ███");
    System.out.println("     ████      ███    ███   ███    ███   ██████████  ███    ███");

    System.out.println("********************************************************************");
    System.out.println("********************************************************************");
}

    public static void imprimirEncabezado(String titulo) {
        System.out.println("\n#############################################################");
        System.out.println("# " + titulo);
        System.out.println("#############################################################");
    }

    public static void imprimirResultadoTabla(String nombre, long tiempoNs, String complejidad) {
        double tiempoMs = tiempoNs / 1_000_000.0;
        System.out.printf("%-20s | %-9.4f ms | %-20s%n", nombre, tiempoMs, complejidad);
    }

    public static void presionarEnter() {
        System.out.println("\n[#] Presione ENTER para continuar...");
        scanner.nextLine();
    }
}