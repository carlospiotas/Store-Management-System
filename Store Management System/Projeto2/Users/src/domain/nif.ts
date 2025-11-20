import { ValueObject } from "../core/domain/ValueObject";
import { Result } from "../core/logic/Result";
import { Guard } from "../core/logic/Guard";

interface NifProps {
  value: string;
}

export class Nif extends ValueObject<NifProps> {
  get value (): string {
    return this.props.value;
  }

  
  private constructor (props: NifProps) {
    super(props);
  }

  public static create (nif: string): Result<Nif> {
    const guardResult = Guard.againstNullOrUndefined(nif, 'nif');
    if (!guardResult.succeeded) {
      return Result.fail<Nif>(guardResult.message);
    } else {
      return Result.ok<Nif>(new Nif({ value: nif}))
    }
  }
}