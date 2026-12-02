/**
  @what Class to support Jackson JSON serializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;

public class an5ElementJsonSer extends an5ObjectJsonSer {
  private static final long serialVersionUID = 1L;
  public an5ElementJsonSer(Class<an5Object> t) {
    super(t);
  }
  public an5ElementJsonSer() {
    this(null);
  }
  @Override
  public void serialize(an5Object val, JsonGenerator gen, SerializationContext provider) {
	an5Element vo =  (an5Element)val;
	gen.writeStartObject();
	gen.writeStringProperty("an5name", vo.an5name);
	// gen.writePropertyName("an5Element");
	gen.writeName("extends");
    super.serialize(val, gen, provider);
	gen.writeEndObject();
  }
}
