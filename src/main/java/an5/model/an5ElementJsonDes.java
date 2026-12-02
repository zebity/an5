/**
  @what Class to support Jackson JSON deserializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;

import tools.jackson.core.JsonParser;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.JsonNode;

public class an5ElementJsonDes extends ValueDeserializer<an5Element> {
  private static final long serialVersionUID = 1L;
  /* public an5ElementJsonDeser(Class<? extends an5Object> t) {
    super(t);
  }
  public an5ElementJsonDeser() {
    this(null);
  } */
  @Override
  public an5Element deserialize(JsonParser jp, DeserializationContext cxt) throws JacksonException {
    JsonNode node = jp.readValueAsTree();
    an5Element res = new an5Element(node);
    return res;
  }
}