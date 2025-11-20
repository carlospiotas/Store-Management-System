import { AggregateRoot } from "../core/domain/AggregateRoot";
import { UniqueEntityID } from "../core/domain/UniqueEntityID";
import { Result } from "../core/logic/Result";
import { UserId } from "./userId";
import { UserEmail } from "./userEmail";
import { Role } from "../domain/role";
import { Guard } from "../core/logic/Guard";
import { PhoneNumber } from "./phoneNumber";
import { UserPassword } from "./userPassword";
import { Morada } from "./morada";
import { Nif } from "./nif";


interface UserProps {
  name: string;
  userName: UserEmail;
  password: UserPassword;
  morada: Morada;
  nif:Nif;
  role: Role;
}

export class User extends AggregateRoot<UserProps> {
  get id (): UniqueEntityID {
    return this._id;
  }

  get userId (): UserId {
    return UserId.caller(this.id)
  }

  get userName (): UserEmail {
    return this.props.userName;
  }

  get name (): string {
    return this.props.name
  }

  get password (): UserPassword {
    return this.props.password;
  }

  get morada (): Morada {
    return this.props.morada;
  }

  get nif (): Nif {
    return this.props.nif;
  }

  get role (): Role {
    return this.props.role;
  }
  
  set role (value: Role) {
      this.props.role = value;
  }

  set name (value: string) {
    this.props.name = value;
}

  private constructor (props: UserProps, id?: UniqueEntityID) {
    super(props, id);
  }

  public static create (props: UserProps, id?: UniqueEntityID): Result<User> {

    const guardedProps = [
      { argument: props.name, argumentName: 'nome' },
      { argument: props.userName, argumentName: 'username' },
      { argument: props.role, argumentName: 'role' },
      { argument: props.password, argumentName: 'password' },
      { argument: props.morada, argumentName: 'morada' },
      { argument: props.nif, argumentName: 'nif' }
    ];


    const guardResult = Guard.againstNullOrUndefinedBulk(guardedProps);


    if (!guardResult.succeeded) {
      return Result.fail<User>(guardResult.message)
    }     
    else {
      const user = new User({
        ...props
      }, id);

      return Result.ok<User>(user);
    }
  }
}