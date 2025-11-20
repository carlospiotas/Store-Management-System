import { Container } from 'typedi';

import { Mapper } from "../core/infra/Mapper";

import {IUserDTO} from "../dto/IUserDTO";

import { User } from "../domain/user";
import { UniqueEntityID } from "../core/domain/UniqueEntityID";

import { UserEmail } from "../domain/userEmail";
import { Role } from "../domain/role";

import { PhoneNumber } from '../domain/phoneNumber';
import { UserPassword } from '../domain/userPassword';
import { Morada } from '../domain/morada';
import { Nif } from '../domain/nif';

export class UserMap extends Mapper<User> {

  public static toDTO( user: User): IUserDTO {
    return {
      //id: user.id.toString(),
      name: user.name,
      username: user.userName.value,
      password: user.password.value,
      morada:user.morada.value,
      nif:user.nif.value,
      role: user.role.name
    } as IUserDTO;
  }

  public static async toDomain (raw: any): Promise<User> {
    const userEmailOrError = UserEmail.create(raw.username);
    const passwordOrError = UserPassword.create({value:raw.password , hashed:true});
    const moradaOrError = Morada.create(raw.morada);
    const nifOrError = Nif.create(raw.nif);
    const role = Role.create(raw.role);


    const userOrError = User.create({
      name: raw.name,
      userName: userEmailOrError.getValue(),
      password: passwordOrError.getValue(),
      morada: moradaOrError.getValue(),
      nif: nifOrError.getValue(),
      role: role.getValue(),
    }, new UniqueEntityID(raw.domainId))

    userOrError.isFailure ? console.log(userOrError.error) : '';
    
    return userOrError.isSuccess ? userOrError.getValue() : null;
  }

  public static toPersistence (user: User): any {
    const a = {
      domainId: user.id.toString(),
      username: user.userName.value,
      name: user.name,
      morada: user.morada.value,
      nif: user.nif.value,
      password: user.password.value,
      role: user.role.name,
    }
    return a;
  }
}