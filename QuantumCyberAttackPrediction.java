import java.util.Random;

public class QuantumCyberAttackPrediction {

    static final int NUM_QUBITS = 10;
    static final int POP_SIZE = 20;
    static final int FEATURES = 5;
    static final int GENERATIONS = 50;
    static Random rand = new Random();

    static double[][] qPopulation = new double[POP_SIZE][NUM_QUBITS];
    static int[][] population = new int[POP_SIZE][NUM_QUBITS];
    static double[] fitness = new double[POP_SIZE];

    static double[][] trainingData;
    static int[] labels;

    public static void main(String[] args) {
        generateSyntheticDataset(200);
        initializeQuantumPopulation();

        int[] bestSolution = null;
        double bestFitness = Double.NEGATIVE_INFINITY;

        for (int gen = 0; gen < GENERATIONS; gen++) {
            observePopulation();
            evaluateFitness();

            int bestIdx = getBestIndex();
            if (fitness[bestIdx] > bestFitness) {
                bestFitness = fitness[bestIdx];
                bestSolution = population[bestIdx].clone();
            }

            updateQuantumGates(bestIdx);

            System.out.println("Generation " + (gen + 1) + " | Best Fitness: " + String.format("%.4f", bestFitness));
        }

        System.out.println("\nOptimal Feature Weight Vector (Quantum-Inspired):");
        printBitVector(bestSolution);

        double[] weights = decodeWeights(bestSolution);
        System.out.println("\nDecoded Weights:");
        for (int i = 0; i < weights.length; i++) {
            System.out.println("Feature " + (i + 1) + ": " + String.format("%.4f", weights[i]));
        }

        System.out.println("\nRunning Attack Prediction on Test Samples...\n");
        runPredictionDemo(weights);
    }

    static void generateSyntheticDataset(int n) {
        trainingData = new double[n][FEATURES];
        labels = new int[n];
        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (int j = 0; j < FEATURES; j++) {
                trainingData[i][j] = rand.nextDouble();
                sum += trainingData[i][j];
            }
            labels[i] = (sum / FEATURES > 0.55) ? 1 : 0;
        }
    }

    static void initializeQuantumPopulation() {
        for (int i = 0; i < POP_SIZE; i++) {
            for (int j = 0; j < NUM_QUBITS; j++) {
                qPopulation[i][j] = Math.PI / 4;
            }
        }
    }

    static void observePopulation() {
        for (int i = 0; i < POP_SIZE; i++) {
            for (int j = 0; j < NUM_QUBITS; j++) {
                double alpha = Math.cos(qPopulation[i][j]);
                double prob0 = alpha * alpha;
                population[i][j] = (rand.nextDouble() < prob0) ? 0 : 1;
            }
        }
    }

    static void evaluateFitness() {
        for (int i = 0; i < POP_SIZE; i++) {
            double[] weights = decodeWeights(population[i]);
            fitness[i] = computeAccuracy(weights);
        }
    }

    static double computeAccuracy(double[] weights) {
        int correct = 0;
        for (int i = 0; i < trainingData.length; i++) {
            double score = 0;
            for (int j = 0; j < FEATURES; j++) {
                score += trainingData[i][j] * weights[j];
            }
            int predicted = (score / FEATURES > 0.55) ? 1 : 0;
            if (predicted == labels[i]) correct++;
        }
        return (double) correct / trainingData.length;
    }

    static double[] decodeWeights(int[] bits) {
        double[] weights = new double[FEATURES];
        int bitsPerFeature = NUM_QUBITS / FEATURES;
        for (int f = 0; f < FEATURES; f++) {
            int value = 0;
            for (int b = 0; b < bitsPerFeature; b++) {
                value = (value << 1) | bits[f * bitsPerFeature + b];
            }
            int maxVal = (1 << bitsPerFeature) - 1;
            weights[f] = (double) value / maxVal;
        }
        return weights;
    }

    static int getBestIndex() {
        int idx = 0;
        for (int i = 1; i < POP_SIZE; i++) {
            if (fitness[i] > fitness[idx]) idx = i;
        }
        return idx;
    }

    static void updateQuantumGates(int bestIdx) {
        double theta = 0.05 * Math.PI;
        for (int i = 0; i < POP_SIZE; i++) {
            for (int j = 0; j < NUM_QUBITS; j++) {
                int bestBit = population[bestIdx][j];
                int currentBit = population[i][j];
                if (currentBit != bestBit) {
                    qPopulation[i][j] += (bestBit == 1) ? theta : -theta;
                    qPopulation[i][j] = Math.max(0, Math.min(Math.PI / 2, qPopulation[i][j]));
                }
            }
        }
    }

    static void printBitVector(int[] bits) {
        StringBuilder sb = new StringBuilder();
        for (int b : bits) sb.append(b);
        System.out.println(sb.toString());
    }

    static void runPredictionDemo(double[] weights) {
        double[][] testSamples = {
            {0.9, 0.8, 0.95, 0.7, 0.85},
            {0.1, 0.2, 0.05, 0.3, 0.15},
            {0.5, 0.6, 0.4, 0.5, 0.55},
            {0.95, 0.9, 0.92, 0.88, 0.91},
            {0.2, 0.1, 0.3, 0.25, 0.2}
        };

        for (int i = 0; i < testSamples.length; i++) {
            double score = 0;
            for (int j = 0; j < FEATURES; j++) {
                score += testSamples[i][j] * weights[j];
            }
            double normScore = score / FEATURES;
            String result = normScore > 0.55 ? "ATTACK DETECTED" : "NORMAL TRAFFIC";
            System.out.println("Sample " + (i + 1) + " | Score: " + String.format("%.4f", normScore) + " | " + result);
        }
    }
}
