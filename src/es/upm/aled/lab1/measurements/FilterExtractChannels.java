package es.upm.aled.lab1.measurements;

/**
 * Filter that extracts the specified channels from an EEGModel.
 * 
 * @author mmiguel, rgarciacarmona
 *
 */
public class FilterExtractChannels implements Filter {

	/**
	 * Builds the Filter. The use from an array of valid channels.
	 * 
	 * @param validChannels The channel numbers to be extracted, starting from 0.
	 */
	public FilterExtractChannels(int[] validChannels) {
	        // Guardamos una copia del array recibido
	        this.validChannels = validChannels.clone();
	    }
		
	

	@Override
	public EEGModel applyFilter(EEGModel eeg) {
	
        Measurement[] originales = eeg.getMeasurements(); // Obtenemos todas las medidas del EEG original
        Measurement[] resultado = new Measurement[originales.length];
        for (int i = 0; i < originales.length; i++) {
            float[] canales = new float[validChannels.length];
            for (int j = 0; j < validChannels.length; j++) {
                canales[j] = originales[i].getChannel(validChannels[j]);
            }
            resultado[i] = new Measurement(canales); // Creamos una nueva medida con los canales filtrados
        }
        return new EEGModel(resultado);    		
		return null;
	}
}
