package com.daml.quickstart.model.ioutrade;

import static com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders.apply;

import com.daml.ledger.javaapi.data.ContractFilter;
import com.daml.ledger.javaapi.data.CreateAndExerciseCommand;
import com.daml.ledger.javaapi.data.CreateCommand;
import com.daml.ledger.javaapi.data.CreatedEvent;
import com.daml.ledger.javaapi.data.DamlRecord;
import com.daml.ledger.javaapi.data.ExerciseCommand;
import com.daml.ledger.javaapi.data.Identifier;
import com.daml.ledger.javaapi.data.Numeric;
import com.daml.ledger.javaapi.data.PackageVersion;
import com.daml.ledger.javaapi.data.Party;
import com.daml.ledger.javaapi.data.Template;
import com.daml.ledger.javaapi.data.Text;
import com.daml.ledger.javaapi.data.Unit;
import com.daml.ledger.javaapi.data.Value;
import com.daml.ledger.javaapi.data.codegen.Choice;
import com.daml.ledger.javaapi.data.codegen.ContractCompanion;
import com.daml.ledger.javaapi.data.codegen.ContractTypeCompanion;
import com.daml.ledger.javaapi.data.codegen.Created;
import com.daml.ledger.javaapi.data.codegen.Exercised;
import com.daml.ledger.javaapi.data.codegen.PrimitiveValueDecoders;
import com.daml.ledger.javaapi.data.codegen.Update;
import com.daml.ledger.javaapi.data.codegen.ValueDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoder;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders;
import com.daml.ledger.javaapi.data.codegen.json.JsonLfReader;
import com.daml.quickstart.model.da.internal.template.Archive;
import com.daml.quickstart.model.da.types.Tuple2;
import com.daml.quickstart.model.iou.Iou;
import java.lang.Deprecated;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class IouTrade extends Template {
  public static final Identifier TEMPLATE_ID = new Identifier("#quickstart", "IouTrade", "IouTrade");

  public static final Identifier TEMPLATE_ID_WITH_PACKAGE_ID = new Identifier("33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242", "IouTrade", "IouTrade");

  public static final String PACKAGE_ID = "33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242";

  public static final String PACKAGE_NAME = "quickstart";

  public static final PackageVersion PACKAGE_VERSION = new PackageVersion(new int[] {0, 0, 1});

  public static final Choice<IouTrade, IouTrade_Accept, Tuple2<Iou.ContractId, Iou.ContractId>> CHOICE_IouTrade_Accept = 
      Choice.create("IouTrade_Accept", value$ -> value$.toValue(), value$ ->
        IouTrade_Accept.valueDecoder().decode(value$), value$ ->
        Tuple2.<com.daml.quickstart.model.iou.Iou.ContractId,
        com.daml.quickstart.model.iou.Iou.ContractId>valueDecoder(v$0 ->
          new Iou.ContractId(v$0.asContractId().orElseThrow(() -> new IllegalArgumentException("Expected value$ to be of type com.daml.ledger.javaapi.data.ContractId")).getValue()),
        v$1 ->
          new Iou.ContractId(v$1.asContractId().orElseThrow(() -> new IllegalArgumentException("Expected value$ to be of type com.daml.ledger.javaapi.data.ContractId")).getValue()))
        .decode(value$), new IouTrade_Accept.JsonDecoder$().get(),
        new Tuple2.JsonDecoder$().get(JsonLfDecoders.contractId(Iou.ContractId::new), JsonLfDecoders.contractId(Iou.ContractId::new)),
        IouTrade_Accept::jsonEncoder,
        _x0 -> _x0.jsonEncoder(JsonLfEncoders::contractId, JsonLfEncoders::contractId));

  public static final Choice<IouTrade, Archive, Unit> CHOICE_Archive = 
      Choice.create("Archive", value$ -> value$.toValue(), value$ -> Archive.valueDecoder()
        .decode(value$), value$ -> PrimitiveValueDecoders.fromUnit.decode(value$),
        new Archive.JsonDecoder$().get(), JsonLfDecoders.unit, Archive::jsonEncoder,
        JsonLfEncoders::unit);

  public static final Choice<IouTrade, TradeProposal_Reject, Unit> CHOICE_TradeProposal_Reject = 
      Choice.create("TradeProposal_Reject", value$ -> value$.toValue(), value$ ->
        TradeProposal_Reject.valueDecoder().decode(value$), value$ ->
        PrimitiveValueDecoders.fromUnit.decode(value$),
        new TradeProposal_Reject.JsonDecoder$().get(), JsonLfDecoders.unit,
        TradeProposal_Reject::jsonEncoder, JsonLfEncoders::unit);

  public static final ContractCompanion.WithoutKey<Contract, ContractId, IouTrade> COMPANION = 
      new ContractCompanion.WithoutKey<>(new ContractTypeCompanion.Package(IouTrade.PACKAGE_ID, IouTrade.PACKAGE_NAME, IouTrade.PACKAGE_VERSION),
        "com.daml.quickstart.model.ioutrade.IouTrade", TEMPLATE_ID, ContractId::new,
        v -> IouTrade.templateValueDecoder().decode(v), IouTrade::fromJson, Contract::new,
        List.of(CHOICE_IouTrade_Accept, CHOICE_Archive, CHOICE_TradeProposal_Reject));

  public final String buyer;

  public final String seller;

  public final Iou.ContractId baseIouCid;

  public final String baseIssuer;

  public final String baseCurrency;

  public final BigDecimal baseAmount;

  public final String quoteIssuer;

  public final String quoteCurrency;

  public final BigDecimal quoteAmount;

  public IouTrade(String buyer, String seller, Iou.ContractId baseIouCid, String baseIssuer,
      String baseCurrency, BigDecimal baseAmount, String quoteIssuer, String quoteCurrency,
      BigDecimal quoteAmount) {
    this.buyer = buyer;
    this.seller = seller;
    this.baseIouCid = baseIouCid;
    this.baseIssuer = baseIssuer;
    this.baseCurrency = baseCurrency;
    this.baseAmount = baseAmount;
    this.quoteIssuer = quoteIssuer;
    this.quoteCurrency = quoteCurrency;
    this.quoteAmount = quoteAmount;
  }

  @Override
  public Update<Created<ContractId>> create() {
    return new Update.CreateUpdate<ContractId, Created<ContractId>>(new CreateCommand(IouTrade.TEMPLATE_ID, this.toValue()), x -> x, ContractId::new);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTrade_Accept} instead
   */
  @Deprecated
  public Update<Exercised<Tuple2<Iou.ContractId, Iou.ContractId>>> createAndExerciseIouTrade_Accept(
      IouTrade_Accept arg) {
    return createAnd().exerciseIouTrade_Accept(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTrade_Accept} instead
   */
  @Deprecated
  public Update<Exercised<Tuple2<Iou.ContractId, Iou.ContractId>>> createAndExerciseIouTrade_Accept(
      Iou.ContractId quoteIouCid) {
    return createAndExerciseIouTrade_Accept(new IouTrade_Accept(quoteIouCid));
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseArchive} instead
   */
  @Deprecated
  public Update<Exercised<Unit>> createAndExerciseArchive(Archive arg) {
    return createAnd().exerciseArchive(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseArchive} instead
   */
  @Deprecated
  public Update<Exercised<Unit>> createAndExerciseArchive() {
    return createAndExerciseArchive(new Archive());
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseTradeProposal_Reject} instead
   */
  @Deprecated
  public Update<Exercised<Unit>> createAndExerciseTradeProposal_Reject(TradeProposal_Reject arg) {
    return createAnd().exerciseTradeProposal_Reject(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseTradeProposal_Reject} instead
   */
  @Deprecated
  public Update<Exercised<Unit>> createAndExerciseTradeProposal_Reject() {
    return createAndExerciseTradeProposal_Reject(new TradeProposal_Reject());
  }

  public static Update<Created<ContractId>> create(String buyer, String seller,
      Iou.ContractId baseIouCid, String baseIssuer, String baseCurrency, BigDecimal baseAmount,
      String quoteIssuer, String quoteCurrency, BigDecimal quoteAmount) {
    return new IouTrade(buyer, seller, baseIouCid, baseIssuer, baseCurrency, baseAmount,
        quoteIssuer, quoteCurrency, quoteAmount).create();
  }

  @Override
  public CreateAnd createAnd() {
    return new CreateAnd(this);
  }

  @Override
  protected ContractCompanion.WithoutKey<Contract, ContractId, IouTrade> getCompanion() {
    return COMPANION;
  }

  public static ValueDecoder<IouTrade> valueDecoder() throws IllegalArgumentException {
    return ContractCompanion.valueDecoder(COMPANION);
  }

  public DamlRecord toValue() {
    ArrayList<DamlRecord.Field> fields = new ArrayList<DamlRecord.Field>(9);
    fields.add(new DamlRecord.Field("buyer", new Party(this.buyer)));
    fields.add(new DamlRecord.Field("seller", new Party(this.seller)));
    fields.add(new DamlRecord.Field("baseIouCid", this.baseIouCid.toValue()));
    fields.add(new DamlRecord.Field("baseIssuer", new Party(this.baseIssuer)));
    fields.add(new DamlRecord.Field("baseCurrency", new Text(this.baseCurrency)));
    fields.add(new DamlRecord.Field("baseAmount", new Numeric(this.baseAmount)));
    fields.add(new DamlRecord.Field("quoteIssuer", new Party(this.quoteIssuer)));
    fields.add(new DamlRecord.Field("quoteCurrency", new Text(this.quoteCurrency)));
    fields.add(new DamlRecord.Field("quoteAmount", new Numeric(this.quoteAmount)));
    return new DamlRecord(fields);
  }

  private static ValueDecoder<IouTrade> templateValueDecoder() throws IllegalArgumentException {
    return value$ -> {
      Value recordValue$ = value$;
      List<DamlRecord.Field> fields$ = PrimitiveValueDecoders.recordCheck(9,0, recordValue$);
      String buyer = PrimitiveValueDecoders.fromParty.decode(fields$.get(0).getValue());
      String seller = PrimitiveValueDecoders.fromParty.decode(fields$.get(1).getValue());
      Iou.ContractId baseIouCid =
          new Iou.ContractId(fields$.get(2).getValue().asContractId().orElseThrow(() -> new IllegalArgumentException("Expected baseIouCid to be of type com.daml.ledger.javaapi.data.ContractId")).getValue());
      String baseIssuer = PrimitiveValueDecoders.fromParty.decode(fields$.get(3).getValue());
      String baseCurrency = PrimitiveValueDecoders.fromText.decode(fields$.get(4).getValue());
      BigDecimal baseAmount = PrimitiveValueDecoders.fromNumeric.decode(fields$.get(5).getValue());
      String quoteIssuer = PrimitiveValueDecoders.fromParty.decode(fields$.get(6).getValue());
      String quoteCurrency = PrimitiveValueDecoders.fromText.decode(fields$.get(7).getValue());
      BigDecimal quoteAmount = PrimitiveValueDecoders.fromNumeric.decode(fields$.get(8).getValue());
      return new IouTrade(buyer, seller, baseIouCid, baseIssuer, baseCurrency, baseAmount,
          quoteIssuer, quoteCurrency, quoteAmount);
    } ;
  }

  public static JsonLfDecoder<IouTrade> jsonDecoder() {
    return JsonLfDecoders.record(Arrays.asList("buyer", "seller", "baseIouCid", "baseIssuer", "baseCurrency", "baseAmount", "quoteIssuer", "quoteCurrency", "quoteAmount"), name -> {
          switch (name) {
            case "buyer": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(0, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            case "seller": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(1, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            case "baseIouCid": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(2, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.contractId(com.daml.quickstart.model.iou.Iou.ContractId::new));
            case "baseIssuer": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(3, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            case "baseCurrency": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(4, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.text);
            case "baseAmount": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(5, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.numeric(10));
            case "quoteIssuer": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(6, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            case "quoteCurrency": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(7, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.text);
            case "quoteAmount": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(8, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.numeric(10));
            default: return null;
          }
        }
        , (Object[] args) -> new IouTrade(JsonLfDecoders.cast(args[0]), JsonLfDecoders.cast(args[1]), JsonLfDecoders.cast(args[2]), JsonLfDecoders.cast(args[3]), JsonLfDecoders.cast(args[4]), JsonLfDecoders.cast(args[5]), JsonLfDecoders.cast(args[6]), JsonLfDecoders.cast(args[7]), JsonLfDecoders.cast(args[8])));
  }

  public static IouTrade fromJson(String json) throws JsonLfDecoder.Error {
    return jsonDecoder().decode(new JsonLfReader(json));
  }

  public JsonLfEncoder jsonEncoder() {
    return JsonLfEncoders.record(
        JsonLfEncoders.Field.of("buyer", apply(JsonLfEncoders::party, buyer)),
        JsonLfEncoders.Field.of("seller", apply(JsonLfEncoders::party, seller)),
        JsonLfEncoders.Field.of("baseIouCid", apply(JsonLfEncoders::contractId, baseIouCid)),
        JsonLfEncoders.Field.of("baseIssuer", apply(JsonLfEncoders::party, baseIssuer)),
        JsonLfEncoders.Field.of("baseCurrency", apply(JsonLfEncoders::text, baseCurrency)),
        JsonLfEncoders.Field.of("baseAmount", apply(JsonLfEncoders::numeric, baseAmount)),
        JsonLfEncoders.Field.of("quoteIssuer", apply(JsonLfEncoders::party, quoteIssuer)),
        JsonLfEncoders.Field.of("quoteCurrency", apply(JsonLfEncoders::text, quoteCurrency)),
        JsonLfEncoders.Field.of("quoteAmount", apply(JsonLfEncoders::numeric, quoteAmount)));
  }

  public static ContractFilter<Contract> contractFilter() {
    return ContractFilter.of(COMPANION);
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null) {
      return false;
    }
    if (!(object instanceof IouTrade)) {
      return false;
    }
    IouTrade other = (IouTrade) object;
    return Objects.equals(this.buyer, other.buyer) && Objects.equals(this.seller, other.seller) &&
        Objects.equals(this.baseIouCid, other.baseIouCid) &&
        Objects.equals(this.baseIssuer, other.baseIssuer) &&
        Objects.equals(this.baseCurrency, other.baseCurrency) &&
        Objects.equals(this.baseAmount, other.baseAmount) &&
        Objects.equals(this.quoteIssuer, other.quoteIssuer) &&
        Objects.equals(this.quoteCurrency, other.quoteCurrency) &&
        Objects.equals(this.quoteAmount, other.quoteAmount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.buyer, this.seller, this.baseIouCid, this.baseIssuer,
        this.baseCurrency, this.baseAmount, this.quoteIssuer, this.quoteCurrency, this.quoteAmount);
  }

  @Override
  public String toString() {
    return String.format("com.daml.quickstart.model.ioutrade.IouTrade(%s, %s, %s, %s, %s, %s, %s, %s, %s)",
        this.buyer, this.seller, this.baseIouCid, this.baseIssuer, this.baseCurrency,
        this.baseAmount, this.quoteIssuer, this.quoteCurrency, this.quoteAmount);
  }

  public static final class ContractId extends com.daml.ledger.javaapi.data.codegen.ContractId<IouTrade> implements Exercises<ExerciseCommand> {
    public ContractId(String contractId) {
      super(contractId);
    }

    @Override
    protected ContractTypeCompanion<? extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, ?>, ContractId, IouTrade, ?> getCompanion(
        ) {
      return COMPANION;
    }

    public static ContractId fromContractId(
        com.daml.ledger.javaapi.data.codegen.ContractId<IouTrade> contractId) {
      return COMPANION.toContractId(contractId);
    }
  }

  public static class Contract extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, IouTrade> {
    public Contract(ContractId id, IouTrade data, Set<String> signatories, Set<String> observers) {
      super(id, data, signatories, observers);
    }

    @Override
    protected ContractCompanion<Contract, ContractId, IouTrade> getCompanion() {
      return COMPANION;
    }

    public static Contract fromIdAndRecord(String contractId, DamlRecord record$,
        Set<String> signatories, Set<String> observers) {
      return COMPANION.fromIdAndRecord(contractId, record$, signatories, observers);
    }

    public static Contract fromCreatedEvent(CreatedEvent event) {
      return COMPANION.fromCreatedEvent(event);
    }
  }

  public interface Exercises<Cmd> extends com.daml.ledger.javaapi.data.codegen.Exercises.Archivable<Cmd> {
    default Update<Exercised<Tuple2<Iou.ContractId, Iou.ContractId>>> exerciseIouTrade_Accept(
        IouTrade_Accept arg) {
      return makeExerciseCmd(CHOICE_IouTrade_Accept, arg);
    }

    default Update<Exercised<Tuple2<Iou.ContractId, Iou.ContractId>>> exerciseIouTrade_Accept(
        Iou.ContractId quoteIouCid) {
      return exerciseIouTrade_Accept(new IouTrade_Accept(quoteIouCid));
    }

    default Update<Exercised<Unit>> exerciseArchive(Archive arg) {
      return makeExerciseCmd(CHOICE_Archive, arg);
    }

    default Update<Exercised<Unit>> exerciseArchive() {
      return exerciseArchive(new Archive());
    }

    default Update<Exercised<Unit>> exerciseTradeProposal_Reject(TradeProposal_Reject arg) {
      return makeExerciseCmd(CHOICE_TradeProposal_Reject, arg);
    }

    default Update<Exercised<Unit>> exerciseTradeProposal_Reject() {
      return exerciseTradeProposal_Reject(new TradeProposal_Reject());
    }
  }

  public static final class CreateAnd extends com.daml.ledger.javaapi.data.codegen.CreateAnd implements Exercises<CreateAndExerciseCommand> {
    CreateAnd(Template createArguments) {
      super(createArguments);
    }

    @Override
    protected ContractTypeCompanion<? extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, ?>, ContractId, IouTrade, ?> getCompanion(
        ) {
      return COMPANION;
    }
  }

  /**
   * Proxies the jsonDecoder(...) static method, to provide an alternative calling synatx, which avoids some cases in generated code where javac gets confused
   */
  public static class JsonDecoder$ {
    public JsonLfDecoder<IouTrade> get() {
      return jsonDecoder();
    }
  }
}
