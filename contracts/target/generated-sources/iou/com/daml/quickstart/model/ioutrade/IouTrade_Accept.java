package com.daml.quickstart.model.ioutrade;

import static com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders.apply;

import com.daml.ledger.javaapi.data.Value;
import com.daml.ledger.javaapi.data.codegen.DamlRecord;
import com.daml.ledger.javaapi.data.codegen.PrimitiveValueDecoders;
import com.daml.ledger.javaapi.data.codegen.ValueDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfReader;
import com.daml.quickstart.model.iou.Iou;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class IouTrade_Accept extends DamlRecord<IouTrade_Accept> {
  public static final String _packageId = "33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242";

  public final Iou.ContractId quoteIouCid;

  public IouTrade_Accept(Iou.ContractId quoteIouCid) {
    this.quoteIouCid = quoteIouCid;
  }

  public static ValueDecoder<IouTrade_Accept> valueDecoder() throws IllegalArgumentException {
    return value$ -> {
      Value recordValue$ = value$;
      List<com.daml.ledger.javaapi.data.DamlRecord.Field> fields$ = PrimitiveValueDecoders.recordCheck(1,0,
          recordValue$);
      Iou.ContractId quoteIouCid =
          new Iou.ContractId(fields$.get(0).getValue().asContractId().orElseThrow(() -> new IllegalArgumentException("Expected quoteIouCid to be of type com.daml.ledger.javaapi.data.ContractId")).getValue());
      return new IouTrade_Accept(quoteIouCid);
    } ;
  }

  public com.daml.ledger.javaapi.data.DamlRecord toValue() {
    ArrayList<com.daml.ledger.javaapi.data.DamlRecord.Field> fields = new ArrayList<com.daml.ledger.javaapi.data.DamlRecord.Field>(1);
    fields.add(new com.daml.ledger.javaapi.data.DamlRecord.Field("quoteIouCid", this.quoteIouCid.toValue()));
    return new com.daml.ledger.javaapi.data.DamlRecord(fields);
  }

  public static JsonLfDecoder<IouTrade_Accept> jsonDecoder() {
    return JsonLfDecoders.record(Arrays.asList("quoteIouCid"), name -> {
          switch (name) {
            case "quoteIouCid": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(0, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.contractId(com.daml.quickstart.model.iou.Iou.ContractId::new));
            default: return null;
          }
        }
        , (Object[] args) -> new IouTrade_Accept(JsonLfDecoders.cast(args[0])));
  }

  public static IouTrade_Accept fromJson(String json) throws JsonLfDecoder.Error {
    return jsonDecoder().decode(new JsonLfReader(json));
  }

  public JsonLfEncoder jsonEncoder() {
    return JsonLfEncoders.record(
        JsonLfEncoders.Field.of("quoteIouCid", apply(JsonLfEncoders::contractId, quoteIouCid)));
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null) {
      return false;
    }
    if (!(object instanceof IouTrade_Accept)) {
      return false;
    }
    IouTrade_Accept other = (IouTrade_Accept) object;
    return Objects.equals(this.quoteIouCid, other.quoteIouCid);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.quoteIouCid);
  }

  @Override
  public String toString() {
    return String.format("com.daml.quickstart.model.ioutrade.IouTrade_Accept(%s)",
        this.quoteIouCid);
  }

  /**
   * Proxies the jsonDecoder(...) static method, to provide an alternative calling synatx, which avoids some cases in generated code where javac gets confused
   */
  public static class JsonDecoder$ {
    public JsonLfDecoder<IouTrade_Accept> get() {
      return jsonDecoder();
    }
  }
}
