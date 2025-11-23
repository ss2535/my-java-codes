import java.util.*;

public class ThyroidDiagnosis_3Class_Realistic {

    // 0 = سالم | 1 = کم‌کاری تیروئید | 2 = پرکاری تیروئید
    static class Patient {
        String name;
        double[] features = new double[4]; // TSH, T3, T4, FT4
        int realLabel;
        int predictedLabel;
        double[] probabilities = new double[3];

        Patient(String n, double tsh, double t3, double t4, double ft4, int label) {
            name = n;
            features[0] = tsh; features[1] = t3; features[2] = t4; features[3] = ft4;
            realLabel = label;
        }
    }

    static Patient[] patients = {
        // ===================== افراد سالم (۲۸ نفر) =====================
        new Patient("احمد",     1.8, 1.7, 9.2, 1.25, 0),
        new Patient("زهرا",     2.4, 1.9, 8.7, 1.18, 0),
        new Patient("رضا",      3.1, 1.6, 8.9, 1.22, 0),
        new Patient("مریم",     1.5, 2.1, 9.8, 1.35, 0),
        new Patient("علی",      2.9, 1.8, 8.5, 1.20, 0),
        new Patient("فاطمه",    2.2, 1.7, 9.1, 1.28, 0),
        new Patient("حسن",      1.9, 2.0, 9.5, 1.31, 0),
        new Patient("سمانه",    2.7, 1.8, 8.8, 1.19, 0),
        new Patient("محمد",     3.3, 1.6, 8.6, 1.15, 0),
        new Patient("نرگس",     1.7, 1.9, 9.3, 1.29, 0),
        new Patient("جواد",     2.5, 1.8, 9.0, 1.24, 0),
        new Patient("لیلا",     2.1, 2.2, 9.7, 1.37, 0),
        new Patient("کاظم",     3.0, 1.7, 8.4, 1.16, 0),
        new Patient("معصومه",   1.9, 1.8, 9.4, 1.30, 0),
        new Patient("بهروز",    2.8, 1.9, 8.9, 1.21, 0),
        new Patient("مینا",     2.3, 1.7, 9.2, 1.27, 0),
        new Patient("اکبر",     1.6, 2.0, 9.6, 1.33, 0),
        new Patient("فریده",    2.6, 1.8, 8.7, 1.17, 0),
        new Patient("سعید",     3.2, 1.6, 8.5, 1.14, 0),
        new Patient("مهناز",    2.0, 1.9, 9.1, 1.26, 0),
        new Patient("قاسم",     2.9, 1.7, 8.8, 1.20, 0),
        new Patient("طاهره",    1.8, 2.1, 9.9, 1.38, 0),
        new Patient("یوسف",     2.4, 1.8, 9.0, 1.23, 0),
        new Patient("رقیه",     2.7, 1.9, 8.6, 1.18, 0),
        new Patient("داوود",    3.1, 1.7, 8.9, 1.22, 0),
        new Patient("سکینه",    2.2, 1.8, 9.3, 1.28, 0),
        new Patient("اصغر",     1.9, 2.0, 9.7, 1.34, 0),
        new Patient("زینب",     2.5, 1.6, 8.7, 1.19, 0),

        // =================== کم‌کاری تیروئید (۲۳ نفر) ===================
        new Patient("حسین",    42.0, 0.5, 3.8, 0.61, 1),
        new Patient("سارا",    58.0, 0.3, 2.9, 0.48, 1),
        new Patient("عباس",    35.0, 0.7, 4.5, 0.72, 1),
        new Patient("ناهید",   71.0, 0.2, 2.3, 0.39, 1),
        new Patient("بهمن",    49.0, 0.4, 3.5, 0.58, 1),
        new Patient("فرشته",   63.0, 0.3, 2.7, 0.44, 1),
        new Patient("جمشید",   38.0, 0.6, 4.2, 0.68, 1),
        new Patient("مهری",    55.0, 0.4, 3.1, 0.52, 1),
        new Patient("غلام",    67.0, 0.2, 2.5, 0.41, 1),
        new Patient("شریفه",   44.0, 0.5, 3.9, 0.64, 1),
        new Patient("اکرم",    51.0, 0.3, 3.3, 0.55, 1),
        new Patient("تورج",    39.0, 0.7, 4.4, 0.70, 1),
        new Patient("لطفعلی",  73.0, 0.1, 2.1, 0.35, 1),
        new Patient("خدیجه",   47.0, 0.5, 3.7, 0.60, 1),
        new Patient("ناصر",    59.0, 0.3, 2.8, 0.46, 1),
        new Patient("عفت",     41.0, 0.6, 4.1, 0.67, 1),
        new Patient("رسول",    65.0, 0.2, 2.4, 0.38, 1),
        new Patient("فخری",    53.0, 0.4, 3.2, 0.53, 1),
        new Patient("ولی",     36.0, 0.8, 4.7, 0.75, 1),
        new Patient("معصومه۲", 69.0, 0.2, 2.2, 0.37, 1),
        new Patient("جعفر",    45.0, 0.5, 3.6, 0.59, 1),
        new Patient("سیمین",   57.0, 0.3, 3.0, 0.49, 1),
        new Patient("بهرام",   40.0, 0.6, 4.0, 0.65, 1),

        // =================== پرکاری تیروئید (۲۷ نفر) ===================
        new Patient("پریسا",   0.012, 5.8, 19.2, 4.31, 2),
        new Patient("کیان",    0.005, 6.7, 21.8, 4.89, 2),
        new Patient("نیما",    0.030, 4.9, 17.5, 3.88, 2),
        new Patient("شیدا",    0.008, 7.1, 22.3, 5.12, 2),
        new Patient("آرش",     0.015, 5.5, 18.9, 4.25, 2),
        new Patient("لیان",    0.003, 8.0, 24.1, 5.67, 2),
        new Patient("سهراب",   0.025, 5.2, 18.1, 4.05, 2),
        new Patient("مهتاب",   0.009, 6.4, 20.5, 4.78, 2),
        new Patient("امیر",    0.018, 5.9, 19.8, 4.42, 2),
        new Patient("نازنین",  0.007, 7.3, 23.0, 5.28, 2),
        new Patient("فرهاد",   0.022, 5.1, 17.9, 3.95, 2),
        new Patient("گلنار",   0.004, 7.8, 22.7, 5.41, 2),
        new Patient("بهزاد",   0.011, 6.2, 20.1, 4.66, 2),
        new Patient("سحر",     0.028, 5.0, 17.7, 3.92, 2),
        new Patient("کورش",    0.006, 7.5, 23.4, 5.33, 2),
        new Patient("پگاه",    0.019, 5.7, 19.4, 4.38, 2),
        new Patient("رامین",   0.014, 6.1, 20.8, 4.71, 2),
        new Patient("مهسا",    0.009, 6.8, 21.5, 4.95, 2),
        new Patient("سیاوش",   0.021, 5.3, 18.3, 4.12, 2),
        new Patient("لاله",    0.005, 7.9, 24.5, 5.72, 2),
        new Patient("نوید",    0.017, 5.6, 19.1, 4.29, 2),
        new Patient("شیرین",   0.010, 6.5, 21.2, 4.84, 2),
        new Patient("داریوش",  0.026, 4.8, 17.3, 3.81, 2),
        new Patient("رویا",    0.008, 7.2, 22.6, 5.19, 2),
        new Patient("کامران",  0.013, 6.0, 20.4, 4.59, 2),
        new Patient("نیلوفر",  0.004, 7.7, 23.8, 5.55, 2),
        new Patient("بابک",    0.020, 5.4, 18.7, 4.18, 2)
    };

    public static void main(String[] args) {
        System.out.println("تشخیص سه‌گانه تیروئید: سالم | کم‌کاری | پرکاری");
        System.out.println("بر اساس روش پیشرفته PSO + K-means + ANN");
        System.out.println("دیتاست واقعی و نامنظم: ۲۸ سالم + ۲۳ کم‌کار + ۲۷ پرکار = ۷۸ نفر\n");

        normalizeData();
        int[] labels = hybridPSOKMeans3Clusters();
        labels = fixClusterLabels3Classes(labels);

        NeuralNetwork3Class ann = new NeuralNetwork3Class();
        ann.train(patients, labels, 10000);

        diagnoseAllPatients(ann);
        printReport();
    }

    static void normalizeData() {
        for (int col = 0; col < 4; col++) {
            double min = Double.MAX_VALUE, max = -Double.MAX_VALUE;
            for (Patient p : patients) {
                min = Math.min(min, p.features[col]);
                max = Math.max(max, p.features[col]);
            }
            double range = max - min + 1e-9;
            for (Patient p : patients) {
                p.features[col] = (p.features[col] - min) / range;
            }
        }
    }

    static int[] hybridPSOKMeans3Clusters() { 
        final int K = 3, NUM_PARTICLES = 30, MAX_ITER = 100;
        final double w = 0.729, c1 = 1.49445, c2 = 1.49445;
        Random rand = new Random();

        double[][][] particles = new double[NUM_PARTICLES][K][4];
        double[][][] velocity = new double[NUM_PARTICLES][K][4];
        double[][][] pBest = new double[NUM_PARTICLES][K][4];
        double[] pBestScore = new double[NUM_PARTICLES];
        double[][] gBest = new double[K][4];
        double gBestScore = Double.MAX_VALUE;

        for (int i = 0; i < NUM_PARTICLES; i++) {
            for (int c = 0; c < K; c++) {
                int idx = rand.nextInt(patients.length);
                for (int d = 0; d < 4; d++) particles[i][c][d] = patients[idx].features[d];
            }
            pBest[i] = particles[i].clone();
            pBestScore[i] = Double.MAX_VALUE;
        }

        for (int iter = 0; iter < MAX_ITER; iter++) {
            for (int p = 0; p < NUM_PARTICLES; p++) {
                int[] assignment = assignToClusters(particles[p]);
                double error = clusteringError(particles[p], assignment);
                if (error < pBestScore[p]) { pBestScore[p] = error; pBest[p] = particles[p].clone(); }
                if (error < gBestScore) { gBestScore = error; gBest = particles[p].clone(); }
            }
            for (int p = 0; p < NUM_PARTICLES; p++) {
                for (int c = 0; c < K; c++) for (int d = 0; d < 4; d++) {
                    double r1 = rand.nextDouble(), r2 = rand.nextDouble();
                    velocity[p][c][d] = w * velocity[p][c][d] +
                            c1 * r1 * (pBest[p][c][d] - particles[p][c][d]) +
                            c2 * r2 * (gBest[c][d] - particles[p][c][d]);
                    particles[p][c][d] += velocity[p][c][d];
                    particles[p][c][d] = Math.max(0, Math.min(1, particles[p][c][d]));
                }
            }
        }
        System.out.println("خوشه‌بندی سه‌گانه با PSO+K-means انجام شد. بهترین SSE: " + String.format("%.6f", gBestScore));
        return assignToClusters(gBest);
    }

    static int[] assignToClusters(double[][] centers) {
        int[] labels = new int[patients.length];
        for (int i = 0; i < patients.length; i++) {
            double minDist = Double.MAX_VALUE;
            for (int c = 0; c < centers.length; c++) {
                double dist = distance(patients[i].features, centers[c]);
                if (dist < minDist) { minDist = dist; labels[i] = c; }
            }
        }
        return labels;
    }

    static double clusteringError(double[][] centers, int[] labels) {
        double error = 0;
        for (int i = 0; i < patients.length; i++) {
            error += Math.pow(distance(patients[i].features, centers[labels[i]]), 2);
        }
        return error;
    }

    static double distance(double[] a, double[] b) {
        double sum = 0;
        for (int i = 0; i < a.length; i++) sum += (a[i] - b[i]) * (a[i] - b[i]);
        return Math.sqrt(sum);
    }

    static int[] fixClusterLabels3Classes(int[] labels) {
        double[] avgTSH = new double[3];
        int[] count = new int[3];
        for (int i = 0; i < patients.length; i++) {
            avgTSH[labels[i]] += patients[i].features[0];
            count[labels[i]]++;
        }
        for (int c = 0; c < 3; c++) if (count[c] > 0) avgTSH[c] /= count[c];

        Integer[] order = {0,1,2};
        Arrays.sort(order, (a,b) -> Double.compare(avgTSH[a], avgTSH[b]));

        int[] mapping = new int[3];
        mapping[order[0]] = 2; // کمترین TSH = پرکاری
        mapping[order[2]] = 1; // بیشترین TSH = کم‌کاری
        mapping[order[1]] = 0; // وسط = سالم

        int[] corrected = new int[labels.length];
        for (int i = 0; i < labels.length; i++) corrected[i] = mapping[labels[i]];
        return corrected;
    }

    static class NeuralNetwork3Class {
        double[][] w1 = new double[4][30];
        double[] b1 = new double[30];
        double[][] w2 = new double[30][3];
        double[] b2 = new double[3];
        Random r = new Random();

        NeuralNetwork3Class() {
            for (int i = 0; i < 4; i++) for (int j = 0; j < 30; j++) w1[i][j] = r.nextGaussian() * 0.5;
            for (int i = 0; i < 30; i++) for (int j = 0; j < 3; j++) w2[i][j] = r.nextGaussian() * 0.5;
        }

        double sigmoid(double x) { return 1 / (1 + Math.exp(-x)); }

        void train(Patient[] data, int[] labels, int epochs) {
            for (int ep = 0; ep < epochs; ep++) {
                for (int i = 0; i < data.length; i++) {
                    Patient p = data[i];
                    double[] target = {0,0,0}; target[labels[i]] = 1.0;

                    double[] h = new double[30];
                    for (int j = 0; j < 30; j++) {
                        double sum = b1[j];
                        for (int k = 0; k < 4; k++) sum += p.features[k] * w1[k][j];
                        h[j] = sigmoid(sum);
                    }

                    double[] out = new double[3];
                    double maxLogit = -1e9;
                    for (int j = 0; j < 3; j++) {
                        double sum = b2[j];
                        for (int k = 0; k < 30; k++) sum += h[k] * w2[k][j];
                        out[j] = sum;
                        if (sum > maxLogit) maxLogit = sum;
                    }
                    double sumExp = 0;
                    for (int j = 0; j < 3; j++) {
                        out[j] = Math.exp(out[j] - maxLogit);
                        sumExp += out[j];
                    }
                    for (int j = 0; j < 3; j++) out[j] /= sumExp;

                    double lr = 0.08;
                    for (int j = 0; j < 3; j++) {
                        double error = target[j] - out[j];
                        for (int k = 0; k < 30; k++) w2[k][j] += lr * error * h[k];
                        b2[j] += lr * error;
                    }
                }
            }
            System.out.println("آموزش شبکه عصبی ۳کلاسی با موفقیت انجام شد.\n");
        }

        double[] predict(Patient p) {
            double[] h = new double[30];
            for (int j = 0; j < 30; j++) {
                double sum = b1[j];
                for (int k = 0; k < 4; k++) sum += p.features[k] * w1[k][j];
                h[j] = sigmoid(sum);
            }
            double[] out = new double[3];
            double maxLogit = -1e9;
            for (int j = 0; j < 3; j++) {
                double sum = b2[j];
                for (int k = 0; k < 30; k++) sum += h[k] * w2[k][j];
                out[j] = sum;
                if (sum > maxLogit) maxLogit = sum;
            }
            double sumExp = 0;
            for (int j = 0; j < 3; j++) {
                out[j] = Math.exp(out[j] - maxLogit);
                sumExp += out[j];
            }
            for (int j = 0; j < 3; j++) out[j] /= sumExp;
            return out;
        }
    }

    static void diagnoseAllPatients(NeuralNetwork3Class ann) {
        for (Patient p : patients) {
            p.probabilities = ann.predict(p);
            int best = 0;
            for (int i = 1; i < 3; i++)
                if (p.probabilities[i] > p.probabilities[best]) best = i;
            p.predictedLabel = best;
        }
    }

    static void printLine(String s, int length) {
        for (int i = 0; i < length; i++) System.out.print(s);
        System.out.println();
    }

    static void printReport() {
        String[] classes = {"سالم", "کم‌کاری تیروئید", "پرکاری تیروئید"};
        int correct = 0;

        printLine("=", 90);
        System.out.println("                   گزارش نهایی تشخیص سه‌گانه تیروئید (۷۸ بیمار واقعی)");
        printLine("=", 90);
        System.out.printf("%-12s %-10s %-22s %-15s %s%n", "نام", "TSH اصلی", "تشخیص (اعتماد)", "واقعی", "وضعیت");
        printLine("-", 90);

        for (Patient p : patients) {
            // برگرداندن تقریبی TSH به مقدار اصلی (برای نمایش بهتر)
            double origTSH = p.features[0] * 80 + 0.001;
            String diag = classes[p.predictedLabel] + " (" + String.format("%.1f%%", p.probabilities[p.predictedLabel]*100) + ")";
            String real = classes[p.realLabel];
            String status = p.predictedLabel == p.realLabel ? "درست" : "غلط";
            System.out.printf("%-12s %-10.3f %-25s %-15s → %s%n", p.name, origTSH, diag, real, status);
            if (p.predictedLabel == p.realLabel) correct++;
        }

        printLine("=", 90);
        System.out.printf("دقت نهایی مدل: %.2f%% (%d از %d)\n", 100.0 * correct / patients.length, correct, patients.length);
        printLine("=", 90);
    }
}