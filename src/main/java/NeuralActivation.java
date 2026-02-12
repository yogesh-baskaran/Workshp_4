public class NeuralActivation {

    /**
     * Processes a raw activation value using a Clipped Leaky ReLU logic.
     * * @param x The raw input (dot product of weights and inputs + bias)
     * @param alpha The leak factor for negative values (e.g., 0.01)
     * @param limit The maximum absolute value allowed (prevents exploding gradients)
     * @return The processed activation
     */
    public double process(double x, double alpha, double limit) {
        // Node 1: Initial check for invalid numerical input
        if (Double.isNaN(x)) { 
            return 0.0; // Node 2
        }

        // Node 3: Check for negative range
        if (x < 0) { 
            double val = x * alpha;
            // Node 4: Lower bound clipping
            if (val < -limit) { 
                return -limit; // Node 5
            }
            return val; // Node 6
        } else {
            // Node 7: Upper bound clipping
            if (x > limit) { 
                return limit; // Node 8
            }
            // Node 9
            return x; 
        }
    }
}
