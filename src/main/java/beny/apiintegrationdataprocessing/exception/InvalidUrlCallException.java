package beny.apiintegrationdataprocessing.exception;

public class InvalidUrlCallException extends ApiIntegrationException {
    public InvalidUrlCallException(String invalidUrl) {
        super(invalidUrl);
    }
}
