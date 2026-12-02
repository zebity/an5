/**
  @what Class to support Jackson JSON serializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;
import java.io.PrintStream;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import an5.model.an5Network.Cloned;

public class an5NetworkJsonSer extends an5ObjectJsonSer {
  private static final long serialVersionUID = 1L;
  public an5NetworkJsonSer(Class<an5Object> t) {
    super(t);
  }
  public an5NetworkJsonSer() {
    this(null);
  }
  @Override
  public void serialize(an5Object val, JsonGenerator gen, SerializationContext provider) {
	an5Network vo = (an5Network)val;
    int i = 0;	
	if (vo.cloned) {
      vo.decoupleClone(vo.clonedFrom, Cloned.ALL);
	}
	gen.writeStartObject();
	gen.writeStringProperty("an5name", vo.an5name);
	
	gen.writeName("services");
    gen.writeStartArray();	
	for (i = 0; i < vo.AN5AT_serviceUnion.size(); i++) {
	  gen.writeStartObject();
	  gen.writeStringProperty("name", vo.AN5AT_serviceUnion.getService(i));
	  int[] cd = vo.AN5AT_serviceUnion.getCardinality(i);
	  gen.writeNumberProperty("min", cd[0]);
	  gen.writeNumberProperty("max", cd[1]);
	  gen.writeEndObject();
    }
	gen.writeEndArray();
	
	gen.writeName("members");
    gen.writeStartArray();
	for (an5Object o: vo.members.values()) {
	  gen.writeStartObject();
	  gen.writeStringProperty("class",  o.getClass().getSimpleName());
	  gen.writeStringProperty("GUID",  o.getGUID());
	  gen.writeEndObject();
    }
	gen.writeEndArray();
	
	gen.writeName("candidates");
    gen.writeStartArray();
	for (an5Object o: vo.candidates.values()) {
	  gen.writeStartObject();
	  gen.writeStringProperty("class",  o.getClass().getSimpleName());
	  gen.writeStringProperty("GUID",  o.getGUID());
	  an5Path po = (an5Path)o;
	  gen.writeName("path");
	  gen.writeStartArray();
	  for (an5Object pmo: po.path.values()) {
		 gen.writeStartObject();
		 gen.writeStringProperty("class",  pmo.getClass().getSimpleName());
		 gen.writeStringProperty("GUID",  pmo.getGUID());
		 gen.writeEndObject();
	  }
	  gen.writeEndArray();
	  gen.writeEndObject();
    }
	gen.writeEndArray();

	gen.writeName("extends");
	super.serialize(val, gen, provider);
	gen.writeEndObject();
  }
}
