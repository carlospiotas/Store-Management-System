import { Router } from 'express';
import auth from './routes/userRoute';
import user from './routes/userRoute';

export default () => {
	const app = Router();

	auth(app);
	user(app);
	
	return app
}