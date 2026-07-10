package com.daml.quickstart.model.iou;

import static com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders.apply;

import com.daml.ledger.javaapi.data.Party;
import com.daml.ledger.javaapi.data.Value;
import com.daml.ledger.javaapi.data.codegen.DamlRecord;
import com.daml.ledger.javaapi.data.codegen.PrimitiveValueDecoders;
import com.daml.ledger.javaapi.data.codegen.ValueDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfReader;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Iou_RemoveObserver extends DamlRecord<Iou_RemoveObserver> {
  public static final String _packageId = "33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242";

  public final String oldObserver;

  public Iou_RemoveObserver(String oldObserver) {
    this.oldObserver = oldObserver;
  }

  public static ValueDecoder<Iou_RemoveObserver> valueDecoder() throws IllegalArgumentException {
    return value$ -> {
      Value recordValue$ = value$;
      List<com.daml.ledger.javaapi.data.DamlRecord.Field> fields$ = PrimitiveValueDecoders.recordCheck(1,0,
          recordValue$);
      String oldObserver = PrimitiveValueDecoders.fromParty.decode(fields$.get(0).getValue());
      return new Iou_RemoveObserver(oldObserver);
    } ;
  }

  public com.daml.ledger.javaapi.data.DamlRecord toValue() {
    ArrayList<com.daml.ledger.javaapi.data.DamlRecord.Field> fields = new ArrayList<com.daml.ledger.javaapi.data.DamlRecord.Field>(1);
    fields.add(new com.daml.ledger.javaapi.data.DamlRecord.Field("oldObserver", new Party(this.oldObserver)));
    return new com.daml.ledger.javaapi.data.DamlRecord(fields);
  }

  public static JsonLfDecoder<Iou_RemoveObserver> jsonDecoder() {
    return JsonLfDecoders.record(Arrays.asList("oldObserver"), name -> {
          switch (name) {
            case "oldObserver": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(0, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            default: return null;
          }
        }
        , (Object[] args) -> new Iou_RemoveObserver(JsonLfDecoders.cast(args[0])));
  }

  public static Iou_RemoveObserver fromJson(String json) throws JsonLfDecoder.Error {
    return jsonDecoder().decode(new JsonLfReader(json));
  }

  public JsonLfEncoder jsonEncoder() {
    return JsonLfEncoders.record(
        JsonLfEncoders.Field.of("oldObserver", apply(JsonLfEncoders::party, oldObserver)));
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null) {
      return false;
    }
    if (!(object instanceof Iou_RemoveObserver)) {
      return false;
    }
    Iou_RemoveObserver other = (Iou_RemoveObserver) object;
    return Objects.equals(this.oldObserver, other.oldObserver);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.oldObserver);
  }

  @Override
  public String toString() {
    return String.format("com.daml.quickstart.model.iou.Iou_RemoveObserver(%s)", this.oldObserver);
  }

  /**
   * Proxies the jsonDecoder(...) static method, to provide an alternative calling synatx, which avoids some cases in generated code where javac gets confused
   */
  public static class JsonDecoder$ {
    public JsonLfDecoder<Iou_RemoveObserver> get() {
      return jsonDecoder();
    }
  }
}
