package com.daml.quickstart.model.iou;

import static com.daml.ledger.javaapi.data.codegen.json.JsonLfEncoders.apply;

import com.daml.ledger.javaapi.data.ContractFilter;
import com.daml.ledger.javaapi.data.CreateAndExerciseCommand;
import com.daml.ledger.javaapi.data.CreateCommand;
import com.daml.ledger.javaapi.data.CreatedEvent;
import com.daml.ledger.javaapi.data.DamlRecord;
import com.daml.ledger.javaapi.data.ExerciseCommand;
import com.daml.ledger.javaapi.data.Identifier;
import com.daml.ledger.javaapi.data.PackageVersion;
import com.daml.ledger.javaapi.data.Party;
import com.daml.ledger.javaapi.data.Template;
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
import java.lang.Deprecated;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class IouTransfer extends Template {
  public static final Identifier TEMPLATE_ID = new Identifier("#quickstart", "Iou", "IouTransfer");

  public static final Identifier TEMPLATE_ID_WITH_PACKAGE_ID = new Identifier("33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242", "Iou", "IouTransfer");

  public static final String PACKAGE_ID = "33065fbbc09b1e3e2ab5c8c6d45621980c9493ea2c572358510be91dd1a79242";

  public static final String PACKAGE_NAME = "quickstart";

  public static final PackageVersion PACKAGE_VERSION = new PackageVersion(new int[] {0, 0, 1});

  public static final Choice<IouTransfer, IouTransfer_Cancel, Iou.ContractId> CHOICE_IouTransfer_Cancel = 
      Choice.create("IouTransfer_Cancel", value$ -> value$.toValue(), value$ ->
        IouTransfer_Cancel.valueDecoder().decode(value$), value$ ->
        new Iou.ContractId(value$.asContractId().orElseThrow(() -> new IllegalArgumentException("Expected value$ to be of type com.daml.ledger.javaapi.data.ContractId")).getValue()),
        new IouTransfer_Cancel.JsonDecoder$().get(), JsonLfDecoders.contractId(Iou.ContractId::new),
        IouTransfer_Cancel::jsonEncoder, JsonLfEncoders::contractId);

  public static final Choice<IouTransfer, IouTransfer_Reject, Iou.ContractId> CHOICE_IouTransfer_Reject = 
      Choice.create("IouTransfer_Reject", value$ -> value$.toValue(), value$ ->
        IouTransfer_Reject.valueDecoder().decode(value$), value$ ->
        new Iou.ContractId(value$.asContractId().orElseThrow(() -> new IllegalArgumentException("Expected value$ to be of type com.daml.ledger.javaapi.data.ContractId")).getValue()),
        new IouTransfer_Reject.JsonDecoder$().get(), JsonLfDecoders.contractId(Iou.ContractId::new),
        IouTransfer_Reject::jsonEncoder, JsonLfEncoders::contractId);

  public static final Choice<IouTransfer, Archive, Unit> CHOICE_Archive = 
      Choice.create("Archive", value$ -> value$.toValue(), value$ -> Archive.valueDecoder()
        .decode(value$), value$ -> PrimitiveValueDecoders.fromUnit.decode(value$),
        new Archive.JsonDecoder$().get(), JsonLfDecoders.unit, Archive::jsonEncoder,
        JsonLfEncoders::unit);

  public static final Choice<IouTransfer, IouTransfer_Accept, Iou.ContractId> CHOICE_IouTransfer_Accept = 
      Choice.create("IouTransfer_Accept", value$ -> value$.toValue(), value$ ->
        IouTransfer_Accept.valueDecoder().decode(value$), value$ ->
        new Iou.ContractId(value$.asContractId().orElseThrow(() -> new IllegalArgumentException("Expected value$ to be of type com.daml.ledger.javaapi.data.ContractId")).getValue()),
        new IouTransfer_Accept.JsonDecoder$().get(), JsonLfDecoders.contractId(Iou.ContractId::new),
        IouTransfer_Accept::jsonEncoder, JsonLfEncoders::contractId);

  public static final ContractCompanion.WithoutKey<Contract, ContractId, IouTransfer> COMPANION = 
      new ContractCompanion.WithoutKey<>(new ContractTypeCompanion.Package(IouTransfer.PACKAGE_ID, IouTransfer.PACKAGE_NAME, IouTransfer.PACKAGE_VERSION),
        "com.daml.quickstart.model.iou.IouTransfer", TEMPLATE_ID, ContractId::new,
        v -> IouTransfer.templateValueDecoder().decode(v), IouTransfer::fromJson, Contract::new,
        List.of(CHOICE_IouTransfer_Cancel, CHOICE_IouTransfer_Reject, CHOICE_Archive,
        CHOICE_IouTransfer_Accept));

  public final Iou iou;

  public final String newOwner;

  public IouTransfer(Iou iou, String newOwner) {
    this.iou = iou;
    this.newOwner = newOwner;
  }

  @Override
  public Update<Created<ContractId>> create() {
    return new Update.CreateUpdate<ContractId, Created<ContractId>>(new CreateCommand(IouTransfer.TEMPLATE_ID, this.toValue()), x -> x, ContractId::new);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Cancel} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Cancel(
      IouTransfer_Cancel arg) {
    return createAnd().exerciseIouTransfer_Cancel(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Cancel} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Cancel() {
    return createAndExerciseIouTransfer_Cancel(new IouTransfer_Cancel());
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Reject} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Reject(
      IouTransfer_Reject arg) {
    return createAnd().exerciseIouTransfer_Reject(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Reject} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Reject() {
    return createAndExerciseIouTransfer_Reject(new IouTransfer_Reject());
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
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Accept} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Accept(
      IouTransfer_Accept arg) {
    return createAnd().exerciseIouTransfer_Accept(arg);
  }

  /**
   * @deprecated since Daml 2.3.0; use {@code createAnd().exerciseIouTransfer_Accept} instead
   */
  @Deprecated
  public Update<Exercised<Iou.ContractId>> createAndExerciseIouTransfer_Accept() {
    return createAndExerciseIouTransfer_Accept(new IouTransfer_Accept());
  }

  public static Update<Created<ContractId>> create(Iou iou, String newOwner) {
    return new IouTransfer(iou, newOwner).create();
  }

  @Override
  public CreateAnd createAnd() {
    return new CreateAnd(this);
  }

  @Override
  protected ContractCompanion.WithoutKey<Contract, ContractId, IouTransfer> getCompanion() {
    return COMPANION;
  }

  public static ValueDecoder<IouTransfer> valueDecoder() throws IllegalArgumentException {
    return ContractCompanion.valueDecoder(COMPANION);
  }

  public DamlRecord toValue() {
    ArrayList<DamlRecord.Field> fields = new ArrayList<DamlRecord.Field>(2);
    fields.add(new DamlRecord.Field("iou", this.iou.toValue()));
    fields.add(new DamlRecord.Field("newOwner", new Party(this.newOwner)));
    return new DamlRecord(fields);
  }

  private static ValueDecoder<IouTransfer> templateValueDecoder() throws IllegalArgumentException {
    return value$ -> {
      Value recordValue$ = value$;
      List<DamlRecord.Field> fields$ = PrimitiveValueDecoders.recordCheck(2,0, recordValue$);
      Iou iou = Iou.valueDecoder().decode(fields$.get(0).getValue());
      String newOwner = PrimitiveValueDecoders.fromParty.decode(fields$.get(1).getValue());
      return new IouTransfer(iou, newOwner);
    } ;
  }

  public static JsonLfDecoder<IouTransfer> jsonDecoder() {
    return JsonLfDecoders.record(Arrays.asList("iou", "newOwner"), name -> {
          switch (name) {
            case "iou": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(0, new com.daml.quickstart.model.iou.Iou.JsonDecoder$().get());
            case "newOwner": return com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.JavaArg.at(1, com.daml.ledger.javaapi.data.codegen.json.JsonLfDecoders.party);
            default: return null;
          }
        }
        , (Object[] args) -> new IouTransfer(JsonLfDecoders.cast(args[0]), JsonLfDecoders.cast(args[1])));
  }

  public static IouTransfer fromJson(String json) throws JsonLfDecoder.Error {
    return jsonDecoder().decode(new JsonLfReader(json));
  }

  public JsonLfEncoder jsonEncoder() {
    return JsonLfEncoders.record(JsonLfEncoders.Field.of("iou", apply(Iou::jsonEncoder, iou)),
        JsonLfEncoders.Field.of("newOwner", apply(JsonLfEncoders::party, newOwner)));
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
    if (!(object instanceof IouTransfer)) {
      return false;
    }
    IouTransfer other = (IouTransfer) object;
    return Objects.equals(this.iou, other.iou) && Objects.equals(this.newOwner, other.newOwner);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.iou, this.newOwner);
  }

  @Override
  public String toString() {
    return String.format("com.daml.quickstart.model.iou.IouTransfer(%s, %s)", this.iou,
        this.newOwner);
  }

  public static final class ContractId extends com.daml.ledger.javaapi.data.codegen.ContractId<IouTransfer> implements Exercises<ExerciseCommand> {
    public ContractId(String contractId) {
      super(contractId);
    }

    @Override
    protected ContractTypeCompanion<? extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, ?>, ContractId, IouTransfer, ?> getCompanion(
        ) {
      return COMPANION;
    }

    public static ContractId fromContractId(
        com.daml.ledger.javaapi.data.codegen.ContractId<IouTransfer> contractId) {
      return COMPANION.toContractId(contractId);
    }
  }

  public static class Contract extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, IouTransfer> {
    public Contract(ContractId id, IouTransfer data, Set<String> signatories,
        Set<String> observers) {
      super(id, data, signatories, observers);
    }

    @Override
    protected ContractCompanion<Contract, ContractId, IouTransfer> getCompanion() {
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
    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Cancel(IouTransfer_Cancel arg) {
      return makeExerciseCmd(CHOICE_IouTransfer_Cancel, arg);
    }

    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Cancel() {
      return exerciseIouTransfer_Cancel(new IouTransfer_Cancel());
    }

    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Reject(IouTransfer_Reject arg) {
      return makeExerciseCmd(CHOICE_IouTransfer_Reject, arg);
    }

    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Reject() {
      return exerciseIouTransfer_Reject(new IouTransfer_Reject());
    }

    default Update<Exercised<Unit>> exerciseArchive(Archive arg) {
      return makeExerciseCmd(CHOICE_Archive, arg);
    }

    default Update<Exercised<Unit>> exerciseArchive() {
      return exerciseArchive(new Archive());
    }

    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Accept(IouTransfer_Accept arg) {
      return makeExerciseCmd(CHOICE_IouTransfer_Accept, arg);
    }

    default Update<Exercised<Iou.ContractId>> exerciseIouTransfer_Accept() {
      return exerciseIouTransfer_Accept(new IouTransfer_Accept());
    }
  }

  public static final class CreateAnd extends com.daml.ledger.javaapi.data.codegen.CreateAnd implements Exercises<CreateAndExerciseCommand> {
    CreateAnd(Template createArguments) {
      super(createArguments);
    }

    @Override
    protected ContractTypeCompanion<? extends com.daml.ledger.javaapi.data.codegen.Contract<ContractId, ?>, ContractId, IouTransfer, ?> getCompanion(
        ) {
      return COMPANION;
    }
  }

  /**
   * Proxies the jsonDecoder(...) static method, to provide an alternative calling synatx, which avoids some cases in generated code where javac gets confused
   */
  public static class JsonDecoder$ {
    public JsonLfDecoder<IouTransfer> get() {
      return jsonDecoder();
    }
  }
}
