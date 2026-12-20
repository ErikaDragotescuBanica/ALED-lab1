package es.upm.aled.lab1.measurements;

/**
 * Filter that extracts the specified period from an EEGModel.
 * 
 * @author mmiguel, rgarciacarmona
 *
 */
public class FilterExtractPeriod implements Filter {

	/**
	 * Builds the Filter from the [min, max] range defining the period that needs to
	 * be extracted. min and max are the indexes of the first and last measurements
	 * of the array obtained by calling the getMeasurements() method of EEGModel,
	 * and represent the starting and ending point of the period to be extracted.
	 * Both indexes are included and max-min must be less than the length of the
	 * Measurements array of the EGG Model.
	 * 
	 * @param min Start of the period to be extracted.
	 * @param max End of the period to be extracted.
	 */
	
	    // Constructor del filtro.
	    public FilterExtractPeriod(int min, int max) {
	        this.min = min;
	        this.max = max;
		
	}

	@Override
	public EEGModel applyFilter(EEGModel eeg) {
		// Recuperamos las medidas del EEG original.
        Measurement[] originales = eeg.getMeasurements();

        // Comprobamos que el intervalo solicitado sea válido.
        if (min < 0 || max < min || max >= originales.length) {

            throw new IllegalArgumentException(
                "Intervalo de medidas no válido"
            );

        }

        // Creamos un array para las medidas seleccionadas.
        // Sumamos 1 porque incluimos tanto min como max.
        Measurement[] resultado = new Measurement[max - min + 1];

        // Recorremos las medidas del intervalo.
        for (int i = min; i <= max; i++) {

            // Guardamos cada medida en el nuevo array.
            resultado[i - min] = originales[i];

        }

        // Devolvemos el EEG con las medidas seleccionadas.
        return new EEGModel(resultado);

    }
}
		
		return null;
	}
}
