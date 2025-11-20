import { IUserPersistence } from '../../dataschema/IUserPersistence';
import mongoose from 'mongoose';

const User = new mongoose.Schema(
  {
    domainId: { 
      type: String,
      unique: true
    },

    name: {
      type: String,
      index: true,
    },

    username: {
      type: String,
      lowercase: true,  
      unique: true,
      index: true,
    },

    password: {
      type: String,
      index: true,
    },

    morada: {
      type: String,
      index: true,
    },

    nif: {
      type: String,
      index: true,
    },

    role: {
      type: String,
      index: true,
    },
  },
  { timestamps: true },
);

export default mongoose.model<IUserPersistence & mongoose.Document>('User', User);
