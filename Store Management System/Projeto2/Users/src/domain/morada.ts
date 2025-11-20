import { ValueObject } from "../core/domain/ValueObject";
import { Result } from "../core/logic/Result";
import { Guard } from "../core/logic/Guard";

interface MoradaProps {
  value: string;
}

export class Morada extends ValueObject<MoradaProps> {
  get value (): string {
    return this.props.value;
  }

  
  private constructor (props: MoradaProps) {
    super(props);
  }

  public static create (morada: string): Result<Morada> {
    const guardResult = Guard.againstNullOrUndefined(morada, 'morada');
    if (!guardResult.succeeded) {
      return Result.fail<Morada>(guardResult.message);
    } else {
      return Result.ok<Morada>(new Morada({ value: morada}))
    }
  }
}